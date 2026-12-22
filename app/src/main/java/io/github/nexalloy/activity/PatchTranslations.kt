package io.github.nexalloy.activity

object PatchTranslations {
    private val nameMap = mapOf(
        // YouTube
        "Add to queue" to "添加到播放队列",
        "Auto captions" to "自动字幕",
        "Bypass image region restrictions" to "绕过图片地区限制",
        "Change header" to "更换顶部图标",
        "Change start page" to "更改启动页面",
        "Channel search" to "频道内搜索",
        "Channel whitelist" to "频道白名单",
        "Copy text" to "复制文本",
        "Copy video link" to "复制视频链接",
        "DeArrow" to "DeArrow 封面与标题替换",
        "Disable Shorts resuming on startup" to "启动时禁止恢复 Shorts",
        "Disable video codecs" to "禁用视频编码器",
        "Download post images" to "下载动态图片",
        "Downloads" to "下载",
        "Enable debugging" to "启用调试",
        "Force original audio" to "强制原始音轨",
        "Hide Shorts components" to "隐藏 Shorts 组件",
        "Hide ads" to "隐藏广告",
        "Hide layout components" to "隐藏界面组件",
        "Hide video action buttons" to "隐藏视频操作按钮",
        "Navigation bar" to "导航栏",
        "Open system share sheet" to "使用系统分享面板",
        "Playback speed" to "播放速度",
        "Remove background playback restrictions" to "解除后台播放限制",
        "Return YouTube Dislike" to "恢复 YouTube 点踩数",
        "Sanitize sharing links" to "净化分享链接",
        "Seekbar" to "进度条",
        "SponsorBlock" to "SponsorBlock 空降兵",
        "Swipe controls" to "滑动控制",
        "Translate posts" to "翻译动态内容",
        "Video quality" to "视频画质",

        // YT Music 补充项
        "Enable exclusive audio playback" to "启用纯音频播放",

        // Reddit 补充项
        "Start as guest" to "以访客模式启动",

        // Google Photos 补充项
        "Enable DCIM folders backup control" to "启用 DCIM 文件夹备份控制",
        "Spoof features" to "伪装设备以解锁功能",

        // Photomath 补充项
        "Unlock plus" to "解锁 Plus",

        // Strava
        "Disable subscription suggestions" to "禁用订阅推荐",
        "Unlock subscription features" to "解锁订阅功能",

        // AllTrails
        "Enable Peak membership" to "启用 Peak 会员",

        // X (NewX)
        "NewX: Custom sharing domain" to "NewX：自定义分享域名",
        "NewX: Customize drawer items" to "NewX：自定义侧边抽屉项",
        "NewX: Gallery profile Photos tab" to "NewX：个人主页照片标签页改为图库",
        "NewX: Hide Videos for you" to "NewX：隐藏为你推荐的视频",
        "NewX: Hide premium upsell" to "NewX：隐藏会员升级提示",
        "NewX: Hide who to follow" to "NewX：隐藏推荐关注",
        "NewX: Open canonical URLs" to "NewX：直接打开原始链接",
        "NewX: Remove ads" to "NewX：移除广告",
        "NewX: Remove share tracking parameters" to "NewX：移除分享追踪参数",
        "NewX: Set default media tab" to "NewX：设置默认媒体标签页",
        "NewX: Show sensitive media" to "NewX：显示敏感媒体内容"
    )

    private val descMap = mapOf(
        // YouTube
        "Overrides the feed flyout 'Play next in queue' with the Morphe video queue." to
            "使用 Morphe 视频队列覆盖信息流弹出菜单中的“接下来播放”。",
        "Adds an option to disable captions from being automatically enabled." to
            "添加禁用自动开启字幕的选项。",
        "Adds an option to use a different host for user avatar and channel images and can fix missing images that are blocked in some countries." to
            "添加使用其他主机加载用户头像和频道图片的选项，可修复部分国家/地区被屏蔽导致图片缺失的问题。",
        "Adds an option to change the header logo in the top left corner of the app." to
            "添加更换应用左上角顶部图标的选项。",
        "Adds an option to set which page the app opens in instead of the homepage." to
            "添加设置应用启动时打开页面（替代首页）的选项。",
        "Adds an option to search inside the channel that is currently open instead of searching all of YouTube." to
            "添加在当前打开的频道内搜索的选项，而不是搜索整个 YouTube。",
        "Adds options to allow whitelisting specific channels to show ads or override playback speeds." to
            "添加允许将特定频道加入白名单以显示广告或覆盖播放速度的选项。",
        "Adds options to copy the video title and comments by tapping and holding them." to
            "添加长按复制视频标题和评论的选项。",
        "Adds options to display buttons in the video player to copy video links." to
            "添加在视频播放器中显示复制视频链接按钮的选项。",
        "Adds options to replace video thumbnails and titles using the DeArrow API, or replace video thumbnails with image captures from the video." to
            "添加使用 DeArrow API 替换视频封面和标题的选项，或将视频封面替换为视频截图。",
        "Adds an option to disable Shorts from resuming on app startup when Shorts were last being watched." to
            "添加上次观看 Shorts 后再次启动应用时禁止恢复 Shorts 的选项。",
        "Adds options to disable or force HDR, and to disable VP9 or AV1 codecs." to
            "添加禁用或强制 HDR，以及禁用 VP9 或 AV1 编码器的选项。",
        "Adds a button and a menu item to download the images and GIFs of posts." to
            "添加下载动态图片和 GIF 的按钮与菜单项。",
        "Adds support to download videos with an external downloader app using the in-app download button or a video player action button, adds an option to download videos in-app, and exports saved videos to the device." to
            "支持通过应用内下载按钮或播放器操作按钮调用外部下载器下载视频，新增应用内下载选项，并将已保存的视频导出到设备。",
        "Adds options for debugging and exporting Morphe logs to the clipboard." to
            "添加调试以及将 Morphe 日志导出到剪贴板的选项。",
        "Adds an option to always use the original audio track." to
            "添加始终使用原始音轨的选项。",
        "Adds options to hide components related to Shorts." to
            "添加隐藏 Shorts 相关组件的选项。",
        "Adds options to hide general ads, Premium promotions and video ads." to
            "添加隐藏常规广告、Premium 推广和视频广告的选项。",
        "Adds options to hide general layout components." to
            "添加隐藏常规界面组件的选项。",
        "Adds options to hide video action buttons in fullscreen and portrait modes." to
            "添加隐藏全屏和竖屏模式下视频操作按钮的选项。",
        "Adds options to hide and change the bottom navigation bar (such as the Shorts button) and the upper navigation toolbar." to
            "添加隐藏和修改底部导航栏（如 Shorts 按钮）及顶部导航工具栏的选项。",
        "Adds an option to always open the system share sheet instead of the in-app share sheet." to
            "添加始终打开系统分享面板（替代应用内分享面板）的选项。",
        "Adds options to customize available playback speeds, set a default playback speed, and show a speed dialog button in the video player." to
            "添加自定义可用倍速、设置默认倍速以及在播放器中显示倍速弹窗按钮的选项。",
        "Removes restrictions on background playback, including playing kids videos in the background." to
            "解除后台播放限制，包括在后台播放儿童视频。",
        "Adds an option to show the dislike count of videos with Return YouTube Dislike, and the like count and like ratio on the thumbnails of feed videos." to
            "添加通过 Return YouTube Dislike 显示视频点踩数的选项，并在信息流视频封面上显示点赞数和点赞率。",
        "Removes the tracking query parameters from shared links." to
            "移除分享链接中的追踪查询参数。",
        "Adds options to show old seekbar thumbnails, disable precise seeking when swiping up on the seekbar, slide to seek instead of playing at 2x speed when pressing and holding, tapping the player seekbar to seek, hiding the video player seekbar, enabling seeking in live streams, expanding the live stream DVR duration, and scrubbing through feed video thumbnails to open a video at the selected time." to
            "添加显示旧版进度条缩略图、上滑禁用精准定位、长按滑动定位（替代 2 倍速）、点击进度条跳转、隐藏播放器进度条、支持直播拖动定位、扩展直播回看时长，以及通过滑动信息流封面按指定时间点打开视频的选项。",
        "Adds options to enable and configure SponsorBlock, which can skip undesired video segments such as sponsored content." to
            "添加启用和配置 SponsorBlock 的选项，可跳过广告片段等不需要的视频段落。",
        "Adds options to enable and configure volume, brightness, playback speed and seek swipe controls." to
            "添加启用和配置音量、亮度、播放速度和进度滑动控制的选项。",
        "Adds a menu item to translate the text of posts." to
            "添加翻译动态文字的菜单项。",
        "Adds options to set default video qualities and always use the advanced video quality menu." to
            "添加设置默认画质以及始终使用高级画质菜单的选项。",

        // YT Music 补充项
        "Enables the option to play audio without video." to
            "启用不加载视频、仅播放音频的选项。",
        "Adds options to hide fullscreen ads, Premium promotions and video ads." to
            "添加隐藏全屏广告、Premium 推广和视频广告的选项。",
        "Adds options to hide navigation bar, labels and buttons." to
            "添加隐藏导航栏、标签和按钮的选项。",

        // Reddit 补充项
        "Adds options to hide ads." to
            "添加隐藏广告的选项。",
        "Adds an option to sanitize sharing links by removing tracking query parameters." to
            "添加通过移除追踪查询参数来净化分享链接的选项。",
        "Skips the forced startup login screen using Reddit's native guest browsing mode." to
            "使用 Reddit 原生访客浏览模式跳过强制启动登录界面。",

        // Google Photos 补充项
        "Disables always on backup for the Camera and other DCIM folders, allowing you to control backup for each folder individually. This will make the app default to having no folders backed up." to
            "禁用相机及其他 DCIM 文件夹的常开备份，允许单独控制每个文件夹的备份；启用后默认不备份任何文件夹。",
        "Spoofs the device to enable Google Pixel exclusive features, including unlimited storage." to
            "伪装设备以启用 Google Pixel 专属功能，包括无限存储空间。",

        // Strava
        "Unlocks \"Routes\", \"Matched Runs\" and \"Segment Efforts\"." to
            "解锁“路线”、“匹配跑步”和“分段挑战”。",

        // AllTrails
        "Enables app features locked behind the subscription paywall." to
            "启用订阅付费墙锁定的应用功能。",

        // X (NewX)
        "Allows for using domains like fxtwitter when sharing tweets/posts." to
            "分享推文/动态时允许使用 fxtwitter 等域名。",
        "Lets you hide selected items from the NewX navigation drawer, and optionally add Messages and Grok shortcuts." to
            "允许隐藏 NewX 侧边抽屉中的指定项目，并可选择添加私信和 Grok 快捷入口。",
        "Replaces the profile Photos timeline with a three-column media gallery." to
            "将个人主页的“照片”时间线替换为三列媒体图库。",
        "Removes the Videos for you carousel from NewX timelines." to
            "从 NewX 时间线中移除“为你推荐的视频”轮播栏。",
        "Hides the premium upsell chip from the NewX home top bar." to
            "隐藏 NewX 首页顶栏的会员升级标签。",
        "Hides recommended-user sections (\"Who to follow\") from NewX timelines and profile pages." to
            "从 NewX 时间线和个人主页中隐藏推荐关注（“推荐关注谁”）板块。",
        "Opens the expanded (canonical) URL directly when clicking links instead of the shortened t.co link." to
            "点击链接时直接打开完整原始链接，而不是 t.co 短链。",
        "Filters promoted posts and modules from NewX timelines." to
            "过滤 NewX 时间线中的推广帖子和模块。",
        "Adds a Links setting to remove the a= and s= attribution parameters from shared X URLs." to
            "在链接设置中添加移除 X 分享链接中 a= 和 s= 追踪参数的选项。",
        "Lets you choose the default sub-tab (Photos or Videos) for the NewX profile media tab." to
            "允许选择 NewX 个人主页媒体标签页的默认子标签（照片或视频）。",
        "Shows sensitive and age-restricted media without confirmation in NewX." to
            "在 NewX 中无需确认直接显示敏感和受年龄限制的媒体内容。"
    )

    fun translateName(original: String): String = nameMap[original] ?: original

    fun translateDescription(original: String?): String? =
        if (original == null) null else (descMap[original] ?: original)
}
