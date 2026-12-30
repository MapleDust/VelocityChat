package fun.qu_an.lib.velocity.api.language;

import net.kyori.adventure.key.Key;
import net.kyori.adventure.translation.Translator;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

import java.nio.file.Path;
import java.text.MessageFormat;
import java.util.Locale;
import java.util.Set;

@SuppressWarnings("unused")
public interface LanguageManager extends Translator {
	@Deprecated
	default void loadOrReload() {
		loadAndRegister();
	}

	default void loadAndRegister() {
		load();
		addToSource();
	}

	/**
	 * 从文件加载或重载语言文件
	 */
	void load();

	/**
	 * 注册翻译器
	 */
	void addToSource();

	/**
	 * 注销翻译器
	 */
	void removeFromSource();

	/**
	 * 创建语言文件加载器，创建完成后需要手动加载语言文件
	 *
	 * @param plugin         插件的实例，用于确定jar包路径，务必准确填写！
	 * @param translationKey 翻译键，不能和已有的重复
	 * @param langsFolder    语言文件输出/读取文件夹
	 * @param langsPathInJar 默认语言文件资源路径
	 * @return LanguageLoader对象
	 * @see LanguageManager#loadOrReload()
	 */
	@Contract("_, _, _, _ -> new")
	static @NotNull LanguageManager create(@NotNull Object plugin, Key translationKey, @NotNull Path langsFolder, @NotNull String langsPathInJar) {
		return new LanguageManagerImpl(plugin, translationKey, langsFolder, langsPathInJar, false);
	}

	/**
	 * 创建语言文件加载器，创建完成后需要手动加载语言文件
	 *
	 * @param plugin         插件的实例，用于确定jar包路径，务必准确填写！
	 * @param translationKey 翻译键，不能和已有的重复
	 * @param langsFolder    语言文件输出/读取文件夹
	 * @param langsPathInJar 默认语言文件资源路径
	 * @param forceUpdate    是否自动更新
	 * @return LanguageLoader对象
	 * @see LanguageManager#loadOrReload()
	 */
	@Contract("_, _, _, _, _ -> new")
	static @NotNull LanguageManager create(@NotNull Object plugin, Key translationKey, @NotNull Path langsFolder, @NotNull String langsPathInJar, boolean forceUpdate) {
		return new LanguageManagerImpl(plugin, translationKey, langsFolder, langsPathInJar, forceUpdate);
	}

	Set<String> keys();

	/**
	 * 是否包含指定的翻译键（任意语言）
	 */
	boolean contains(@NotNull String key);

	/**
	 * 设置默认语言，找不到对应语言的翻译时使用
	 */
	void defaultLocale(@NotNull Locale locale);

	void register(@NotNull String key, @NotNull Locale locale, @NotNull MessageFormat format);

	void unregister(@NotNull String key);
}
