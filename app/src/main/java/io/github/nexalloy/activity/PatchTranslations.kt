package io.github.nexalloy.activity

object PatchTranslations {
    private val nameMap = mapOf(
        "Add to queue" to "添加到播放队列",
        "Auto captions" to "自动字幕",
        "Bypass image region restrictions" to "绕过图片地区限制",
        "Change header" to "更换顶部图标",
        "Change start page" to "更改启动页面",
        "Channel search" to "频道内搜索",
        "Channel whitelist" to "频道白名单"
        // 后续把剩下的英文补丁名按同样格式补充到这里
    )

    private val descMap = mapOf(
        "Overrides the feed flyout 'Play next in queue' with the Morphe video queue." to
            "使用 Morphe 视频队列覆盖信息流菜单中的“接下来播放”。",
        "Adds an option to disable captions from being automatically enabled." to
            "添加禁用自动开启字幕的选项。",
        "Adds an option to use a different host for user avatar and channel images and can fix missing images that are blocked in some countries." to
            "添加使用其他主机加载用户头像和频道图片的选项，可修复部分国家/地区无法显示图片的问题。",
        "Adds an option to change the header logo in the top left corner of the app." to
            "添加更换应用左上角顶部 Logo 的选项。",
        "Adds an option to set which page the app opens in instead of the homepage." to
            "添加设置应用启动时默认打开页面的选项（替代首页）。",
        "Adds an option to search inside the channel that is currently open instead of searching all of YouTube." to
            "添加在当前打开的频道内进行搜索的选项，而不是搜索整个 YouTube。"
        // 后续把剩下的英文描述按同样格式补充到这里
    )

    fun translateName(original: String): String = nameMap[original] ?: original

    fun translateDescription(original: String?): String? =
        if (original == null) null else (descMap[original] ?: original)
}
