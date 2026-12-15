# 抖音、快手、小红书、B站短视频去水印解析 API 接口示例

[下载兔解析工具](https://www.xiazaitu.com/) 提供聚合短视频去水印解析 API，通过一个统一的 HTTP 接口，提交短视频或图文作品分享链接，即可获取接口返回的作品信息、封面、视频资源或图片组等数据。

本项目整理了下载兔短视频解析 API 的多语言调用示例，包含 **Python、Java、PHP 和 cURL**，方便开发者快速了解请求参数、接入方式和 JSON 响应结构。

- **官方网站：** https://www.xiazaitu.com/
- **API 接口文档：** https://www.xiazaitu.com/open/group-doc.html

> 本仓库提供 API 客户端调用示例，不包含服务端解析程序。接口支持范围、调用额度、价格及使用规则请以官网最新文档为准。

## 一、项目介绍

短视频平台通常会为分享内容生成短链接或带有分享文案的链接。开发者如果需要在自己的应用或服务端程序中处理这些链接，可以通过统一的短视频解析 API 发起请求，并根据 JSON 响应处理作品信息及可用媒体资源。

下载兔短视频解析 API 将多个平台的链接解析请求统一为一个接口，开发者无需针对每个平台分别设计一套 HTTP 请求格式。

本项目适用于以下开发场景：

- 在 Java、Python、PHP 等后端项目中接入短视频解析能力。
- 开发短视频链接处理工具或内部测试工具。
- 根据接口响应区分视频作品和图文作品。
- 获取接口返回的作品标题、作者、封面、视频链接或图片列表等信息。
- 学习使用 HTTP POST 和 JSON 格式调用 REST API。

## 二、支持的平台

根据官方 API 文档，接口支持抖音、快手、小红书、哔哩哔哩、皮皮虾、微博、好看、头条、微视、视频号、TikTok、 Instagram、Facebook 等 100+ 平台的短视频或图文作品链接。

部分平台示例：

| 平台 | 常见分享链接示例 |
| --- | --- |
| 抖音 | `https://v.douyin.com/xxxxxx/` |
| 快手 | `https://v.kuaishou.com/xxxxxx` |
| 小红书 | `https://xhslink.com/xxxxxx` |
| 哔哩哔哩（B站） | `https://b23.tv/xxxxxx` |
| 微博 | 以平台实际分享链接为准 |
| TikTok | 以平台实际分享链接为准 |
| Instagram | 以平台实际分享链接为准 |
| Facebook | 以平台实际分享链接为准 |

以上仅为部分平台示例。平台支持情况可能调整，具体以[官方 API 接口文档](https://www.xiazaitu.com/open/group-doc.html)为准。

## 三、API 接口说明

### 3.1 请求地址

| 配置项 | 内容 |
| --- | --- |
| 接口地址 | `https://api.xiazaitu.com/api/parseVideoUrl` |
| 请求方式 | `POST` |
| 请求格式 | `application/json` |
| 响应格式 | JSON |
| 身份鉴权 | 需要 API Token |

### 3.2 请求参数

| 参数 | 类型 | 必填 | 说明 |
| --- | --- | --- | --- |
| `url` | String | 是 | 需要解析的短视频或图文作品分享链接，自动识别受支持的平台 |
| `token` | String | 是 | API 调用凭证，可根据官方文档获取 |

请求示例：

```json
{
  "url": "https://v.douyin.com/iLxWK7jr/",
  "token": "YOUR_API_TOKEN"
}
```

**如何获取分享链接？**

在对应平台 App 中打开作品，点击「分享」并复制链接。部分平台复制的内容可能包含作品描述文字，只需提取其中的分享 URL，再将其作为 `url` 参数传入即可。接口支持的短链接和长链接形式以官方文档为准。

### 3.3 请求头

```http
Content-Type: application/json
Accept: application/json
```

## 四、多语言调用示例

仓库提供以下示例代码：

| 语言 | 示例文件 |
| --- | --- |
| Python | [parse_video.py](examples/python/parse_video.py) |
| Java | [ParseVideoExample.java](examples/java/ParseVideoExample.java) |
| PHP | [parse_video.php](examples/php/parse_video.php) |
| Shell / cURL | [parse_video.sh](examples/curl/parse_video.sh) |

### 4.1 Python 调用示例

安装依赖：

```bash
pip install -r examples/python/requirements.txt
```

设置 API Token：

```bash
# Linux / macOS
export XIAZAITU_API_TOKEN="YOUR_API_TOKEN"
```

Windows PowerShell：

```powershell
$env:XIAZAITU_API_TOKEN="YOUR_API_TOKEN"
```

运行示例：

```bash
python examples/python/parse_video.py "https://v.douyin.com/iLxWK7jr/"
```

Python 示例使用 `requests` 发送 POST 请求，并将接口返回的 JSON 数据格式化输出。

### 4.2 Java 调用示例

示例使用 Java 自带的 `HttpURLConnection` 发起 HTTP POST 请求，不需要额外引入 HTTP 客户端依赖。

设置环境变量 `XIAZAITU_API_TOKEN` 后执行：

```bash
javac examples/java/ParseVideoExample.java
java -cp examples/java ParseVideoExample "https://v.douyin.com/iLxWK7jr/"
```

### 4.3 PHP 调用示例

PHP 示例使用 cURL 扩展发送 JSON 请求。运行前请确保 PHP 已启用 cURL 扩展，并设置 `XIAZAITU_API_TOKEN` 环境变量。

```bash
php examples/php/parse_video.php "https://v.douyin.com/iLxWK7jr/"
```

### 4.4 cURL 调用示例

也可以直接使用 cURL 调用接口：

```bash
curl -X POST "https://api.xiazaitu.com/api/parseVideoUrl" \
  -H "Content-Type: application/json" \
  -H "Accept: application/json" \
  -d '{
    "url": "https://v.douyin.com/iLxWK7jr/",
    "token": "YOUR_API_TOKEN"
  }'
```

请将示例中的 `YOUR_API_TOKEN` 替换为自己的 API Token。

## 五、API 响应参数说明

接口采用 JSON 格式返回数据。以下为成功响应结构示例，作品内容及资源地址均为示意：

```json
{
  "status": 200,
  "success": true,
  "message": "操作成功",
  "data": {
    "platform": "douyin",
    "title": "作品标题或文案",
    "author": "作者昵称",
    "avatar": "https://example.com/avatar.jpg",
    "coverUrls": "https://example.com/cover.jpg",
    "videoUrls": "https://example.com/video.mp4",
    "images": null,
    "musicUrl": "https://example.com/music.mp3",
    "leftTimes": 1000,
    "isVideo": true,
    "like": 1024,
    "comment": 86,
    "collect": 512,
    "createTime": "2025-04-27 17:06:46"
  },
  "time": "2025-04-27 21:37:46"
}
```

### 5.1 常见响应字段

| 字段 | 说明 |
| --- | --- |
| `status` | 业务状态码：200 表示成功，500 表示请求或解析失败，429 表示剩余解析额度不足 |
| `success` | 本次请求是否成功 |
| `message` | 接口返回的提示信息 |
| `data` | 解析结果数据 |
| `data.platform` | 识别到的平台标识，例如 `douyin`、`kuaishou`、`xiaohongshu`、`bilibili` |
| `data.title` | 作品标题或文案 |
| `data.author` | 作者昵称 |
| `data.avatar` | 作者头像链接 |
| `data.coverUrls` | 作品封面图片链接 |
| `data.videoUrls` | 视频资源链接，图文作品可能为空 |
| `data.images` | 图文作品解析得到的图片链接数组 |
| `data.musicUrl` | 作品背景音乐链接，部分平台支持 |
| `data.leftTimes` | 剩余解析次数 |
| `data.isVideo` | 是否为视频作品，`false` 表示图文作品 |
| `data.like` | 点赞数，部分平台支持 |
| `data.comment` | 评论数，部分平台支持 |
| `data.collect` | 收藏数，部分平台支持 |
| `data.createTime` | 作品发布时间，部分平台支持 |
| `time` | 接口响应时间 |

部分字段可能因平台、作品类型或源内容不同而缺失，实际处理时应做好空值判断。

### 5.2 视频作品与图文作品的处理

接口同时支持视频和图文作品。建议通过 `data.isVideo` 判断作品类型：

- 当 `data.isVideo` 为 `true` 时，按照视频作品处理，读取 `data.videoUrls` 等相关字段。
- 当 `data.isVideo` 为 `false` 时，表示图文作品，应读取 `data.images` 图片数组。
- 图文作品的 `data.videoUrls` 可能为 `null`，不要将其直接当作视频链接使用。

## 六、错误状态码说明

| 状态码 | 含义 | 建议处理方式 |
| --- | --- | --- |
| `200` | 解析成功 | 读取 `data` 中的作品信息和资源链接 |
| `500` | 请求参数不合法、分享链接不符合要求或解析失败 | 检查链接格式、有效性及平台支持情况 |
| `429` | 剩余解析次数不足 | 检查账户额度，根据需要购买解析次数 |

错误响应示例：

```json
{
  "status": 429,
  "success": false,
  "message": "剩余解析次数不足，请充值后再试！",
  "data": null,
  "time": "2025-04-27 21:37:46"
}
```

实际开发中还应处理网络超时、HTTP 请求异常以及 JSON 解析失败等情况。不要对参数错误或额度不足的请求进行无限重试。

## 七、API Token 与安全建议

1. API Token 是接口调用凭证，不要将真实 Token 提交到公开 GitHub 仓库。
2. 建议通过环境变量或服务端密钥管理工具保存 Token。
3. 不建议在浏览器前端 JavaScript 中直接暴露私人 Token。
4. 为 HTTP 请求设置合理的连接超时和读取超时。
5. 根据接口返回的 `success`、`status` 和 `message` 处理业务结果。

## 八、使用说明与版权提示

本接口仅供学习与个人研究使用，请勿用于任何商业侵权用途。短视频和图文作品的版权归相关平台及原作者所有。

使用接口时，请遵守目标平台的服务条款、适用法律法规以及作品版权和隐私要求。只有在拥有合法权限或获得必要授权的情况下，才应解析、保存、使用或传播相关内容。

本站不提供和存储任何视频及图片。具体使用限制请阅读[官方 API 文档](https://www.xiazaitu.com/open/group-doc.html)。

## 九、官方链接

- **下载兔解析工具官方网站：** https://www.xiazaitu.com/
- **短视频解析 API 接口文档：** https://www.xiazaitu.com/open/group-doc.html

如需了解 API Token 获取方式、接口调用额度、最新支持平台和接入规则，请以官网 API 文档为准。

## 十、参与贡献

欢迎开发者提交 Issue 或 Pull Request，完善不同语言的 API 调用示例、异常处理逻辑和文档说明。

提交代码或问题反馈时，请勿上传真实 API Token、个人隐私信息或未经授权的作品资源。

## License

本仓库中的示例代码采用 MIT License，详见 [LICENSE](LICENSE)。
