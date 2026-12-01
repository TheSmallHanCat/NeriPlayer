package moe.ouom.neriplayer.data.model.settings.navigation

/** 未设置启动页或读取失败时使用的兜底路由, 与设置项 defaultString 保持一致. */
const val DEFAULT_START_DESTINATION = "home"

/** 未设置媒体库默认标签或取值无效时使用的兜底标签, 与设置项默认值保持一致. */
const val DEFAULT_LIBRARY_TAB = "local"

/** 媒体库默认标签允许的取值, 与媒体库一级标签一一对应. */
val LIBRARY_TAB_CHOICES: Set<String> = setOf(
    DEFAULT_LIBRARY_TAB,
    "favorite",
    "my_music",
    "ytmusic",
    "netease",
    "bili"
)

/**
 * 启动页偏好的同步快照.
 *
 * DataStore 的首次发射是异步的, 只靠它会让首帧落在兜底路由再补一次跳转;
 * 这份快照让首帧就能拿到用户已确定的选择, 包括媒体库首次打开时停留的标签.
 */
data class StartDestinationSnapshot(
    val startDestination: String = DEFAULT_START_DESTINATION,
    val libraryTab: String = DEFAULT_LIBRARY_TAB
)
