package de.oliver.fancylib.translations.message;

import de.oliver.fancylib.translations.TextConfig;
import net.kyori.adventure.text.Component;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class EmptyMessage extends Message {

    public EmptyMessage(TextConfig config) {
        super(config);
    }

    @Override
    public Message replace(String placeholder, String replacement) {
        return this;
    }

    @Override
    public Message replaceStripped(String placeholder, String replacement) {
        return this;
    }

    @Override
    public Message withPrefix() {
        return this;
    }

    @Override
    public Message primary() {
        return this;
    }

    @Override
    public Message secondary() {
        return this;
    }

    @Override
    public Message success() {
        return this;
    }

    @Override
    public Message warning() {
        return this;
    }

    @Override
    public Message error() {
        return this;
    }

    @Override
    public Message applyCustomPlaceholders() {
        return this;
    }

    @Override
    public Component buildComponent() {
        return Component.empty();
    }

    @Override
    public Message copy() {
        return this;
    }

    @Override
    public void send(CommandSender receiver) {
        // Empty
    }

    @Override
    public void actionbar(Player receiver) {
        // Empty
    }
}
