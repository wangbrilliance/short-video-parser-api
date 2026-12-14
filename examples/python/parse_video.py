import json
import os
import sys

import requests

API_URL = "https://api.xiazaitu.com/api/parseVideoUrl"
TIMEOUT_SECONDS = 30


def parse_video(share_url: str, token: str) -> dict:
    """Call the XiaZaiTu short-video parsing API."""
    response = requests.post(
        API_URL,
        json={"url": share_url, "token": token},
        headers={"Accept": "application/json"},
        timeout=TIMEOUT_SECONDS,
    )
    response.raise_for_status()

    try:
        result = response.json()
    except requests.exceptions.JSONDecodeError as exc:
        raise RuntimeError("API returned a non-JSON response") from exc

    if not result.get("success"):
        raise RuntimeError(
            f"API error (status={result.get('status')}): "
            f"{result.get('message', 'Unknown error')}"
        )
    return result


if __name__ == "__main__":
    if len(sys.argv) < 2:
        raise SystemExit(
            'Usage: python parse_video.py "https://v.douyin.com/..."'
        )

    api_token = os.getenv("XIAZAITU_API_TOKEN")
    if not api_token:
        raise SystemExit("Please set the XIAZAITU_API_TOKEN environment variable.")

    try:
        data = parse_video(sys.argv[1], api_token)
        print(json.dumps(data, ensure_ascii=False, indent=2))
    except requests.RequestException as exc:
        raise SystemExit(f"Network/HTTP error: {exc}")
    except RuntimeError as exc:
        raise SystemExit(str(exc))
