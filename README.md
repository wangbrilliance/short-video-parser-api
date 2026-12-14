# Short Video Parser API Examples

多语言调用示例：通过一个统一的 HTTP API，解析受支持平台的短视频或图文分享链接，并获取接口返回的媒体资源信息。

> 本仓库是 API 接入示例，不包含平台解析实现。实际可用平台、参数、返回字段及计费规则，请以官方文档为准。

## 项目与文档

- 下载兔官网：https://www.xiazaitu.com/
- API 接口文档：https://www.xiazaitu.com/open/group-doc.html

## API 概览

| 项目 | 内容 |
| --- | --- |
| Endpoint | `https://api.xiazaitu.com/api/parseVideoUrl` |
| Method | `POST` |
| Content-Type | `application/json` |
| 鉴权 | 请求 JSON 中传入 `token` |
| 核心参数 | `url`：平台分享链接；`token`：API 调用凭证 |

接口文档介绍了抖音、快手、小红书、哔哩哔哩、微博、TikTok、Instagram、Facebook 等平台。平台支持情况可能调整，请查看最新文档。

## 快速开始

请求示例：

```json
{
  "url": "https://v.douyin.com/your-share-link/",
  "token": "YOUR_API_TOKEN"
}
```

成功响应示意（字段及内容以实际接口响应为准）：

```json
{
  "status": 200,
  "success": true,
  "message": "操作成功",
  "data": {
    "platform": "douyin",
    "title": "作品标题",
    "author": "作者昵称",
    "coverUrls": "https://example.com/cover.jpg",
    "videoUrls": "https://example.com/video.mp4",
    "images": null,
    "isVideo": true,
    "leftTimes": 100
  },
  "time": "2026-01-01 12:00:00"
}
```

## 示例代码

- [Python](examples/python/parse_video.py)
- [Java 8+](examples/java/ParseVideoExample.java)
- [PHP](examples/php/parse_video.php)
- [cURL](examples/curl/parse_video.sh)

### Python

安装依赖：

```bash
pip install -r examples/python/requirements.txt
```

设置环境变量 `XIAZAITU_API_TOKEN` 后运行：

```bash
# macOS / Linux
export XIAZAITU_API_TOKEN="YOUR_API_TOKEN"
python examples/python/parse_video.py "https://v.douyin.com/your-share-link/"
```

```powershell
# Windows PowerShell
$env:XIAZAITU_API_TOKEN="YOUR_API_TOKEN"
python examples/python/parse_video.py "https://v.douyin.com/your-share-link/"
```

### Java

将 `XIAZAITU_API_TOKEN` 设置为你的 API Token，然后编译运行：

```bash
javac examples/java/ParseVideoExample.java
java -cp examples/java ParseVideoExample "https://v.douyin.com/your-share-link/"
```

### PHP

```bash
export XIAZAITU_API_TOKEN="YOUR_API_TOKEN"
php examples/php/parse_video.php "https://v.douyin.com/your-share-link/"
```

### cURL

```bash
export XIAZAITU_API_TOKEN="YOUR_API_TOKEN"
bash examples/curl/parse_video.sh "https://v.douyin.com/your-share-link/"
```

## 返回数据说明

常见字段包括：

| 字段 | 说明 |
| --- | --- |
| `status` | 业务状态码；文档示例中 200 表示成功，429 表示剩余次数不足 |
| `success` | 是否成功 |
| `message` | 接口提示信息 |
| `data.platform` | 识别到的平台标识 |
| `data.title` | 作品标题或文案 |
| `data.author` | 作者昵称（如有） |
| `data.coverUrls` | 封面资源地址 |
| `data.videoUrls` | 视频资源地址；图文作品可能为空 |
| `data.images` | 图文作品图片地址数组（如有） |
| `data.musicUrl` | 背景音乐地址（部分平台支持） |
| `data.isVideo` | 是否为视频；`false` 表示图文作品 |
| `data.leftTimes` | 剩余解析次数 |

**注意：** 图文作品应根据 `data.isVideo` 判断类型。不要假设每次响应都包含可用的 `videoUrls`。

## 错误处理建议

- `success` 为 `false` 时，读取 `message` 并向调用方展示合适提示。
- `status` 为 `429` 时，检查 API 剩余次数及账户额度。
- 网络超时、HTTP 非 2xx 或响应不是合法 JSON 时，应按网络/API 异常处理。
- 不要把 API Token 写入公开仓库、前端代码或日志。建议使用环境变量或服务端密钥管理。
- 请合理设置超时和重试策略；不要对额度不足、参数错误等业务错误无限重试。

## 使用与版权提示

请遵守目标平台的服务条款、适用法律法规及作品版权要求。仅在你拥有合法权限或获得必要授权的情况下处理、保存或使用相关内容。请勿将解析结果用于侵犯他人版权、隐私或其他合法权益的用途。

接口的用途限制、计费规则、支持平台和最新参数以官方 API 文档为准：
https://www.xiazaitu.com/open/group-doc.html

## 反馈

如需了解接口接入方式、Token 获取及最新接口说明，请访问 [下载兔官网](https://www.xiazaitu.com/) 或阅读 [API 文档](https://www.xiazaitu.com/open/group-doc.html)。
