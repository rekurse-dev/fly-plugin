package com.rekurse.flyplugin.utils;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import net.kyori.adventure.text.minimessage.tag.resolver.Placeholder;

public final class Utils {

    private static final MiniMessage MINI_MESSAGE = MiniMessage.miniMessage();

    private Utils() {
        // utility class
    }

    public static Component mm(String message, TagResolver... placeholders) {
        return MINI_MESSAGE.deserialize(message, placeholders);
    }

    public static TagResolver playerPlaceholder(String playerName) {
        return Placeholder.unparsed("player", playerName);
    }
}
