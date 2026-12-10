package ru.moron.cartfix.commands;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;
import ru.moron.cartfix.CartFix;

public class CartFixCommand implements CommandExecutor {

    private final CartFix plugin;

    public CartFixCommand(CartFix plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        if (!sender.isOp()) {
            sender.sendMessage("§c[CartFix] Эта команда доступна только операторам сервера (OP)!");
            return true;
        }

        if (args.length == 1 && args[0].equalsIgnoreCase("reload")) {
            plugin.reloadConfig();
            sender.sendMessage("§a[CartFix] Конфиг перезагружен!");
            return true;
        }
// это пиздец я его переписывал

        if (args.length == 2) {
            try {
                double value = Double.parseDouble(args[1]);
                if (args[0].equalsIgnoreCase("damage")) {
                    plugin.getConfig().set("damage-multiplier", value);
                    plugin.saveConfig();
                    sender.sendMessage("§a[CartFix] Множитель урона изменен на: §e" + value);
                    return true;
                }
                if (args[0].equalsIgnoreCase("radius")) {
                    plugin.getConfig().set("radius-multiplier", value);
                    plugin.saveConfig();
                    sender.sendMessage("§a[CartFix] Множитель радиуса изменен на: §e" + value);
                    return true;
                }
            } catch (NumberFormatException e) {
                sender.sendMessage("§c[CartFix] Укажите другое число (например: 1.1)");
                return true;
            }
        }

        sender.sendMessage("§eИспользование: /cartfix <damage | radius> <число> или /cartfix reload");
        return true; // БЛЯТЬ ОНО СКЛЕИВАЛОСЬ
    }
}
