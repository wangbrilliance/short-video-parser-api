#!/usr/bin/env bash
set -euo pipefail

SHARE_URL="${1:-}"
TOKEN="${XIAZAITU_API_TOKEN:-}"

if [[ -z "$SHARE_URL" ]]; then
  echo 'Usage: bash parse_video.sh "https://v.douyin.com/..."' >&2
  exit 1
fi

if [[ -z "$TOKEN" ]]; then
  echo "Please set XIAZAITU_API_TOKEN." >&2
  exit 1
fi

# jq is optional; without it, curl prints the raw JSON response.
curl --fail-with-body --silent --show-error \
  --connect-timeout 10 --max-time 30 \
  -X POST "https://api.xiazaitu.com/api/parseVideoUrl" \
  -H "Content-Type: application/json" \
  -H "Accept: application/json" \
  --data "$(python3 -c 'import json,os,sys; print(json.dumps({"url":sys.argv[1],"token":os.environ["XIAZAITU_API_TOKEN"]}))' "$SHARE_URL")"
echo
