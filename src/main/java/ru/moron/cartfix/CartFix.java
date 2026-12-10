package ru.moron.cartfix;

import org.bukkit.plugin.java.JavaPlugin;
import ru.moron.cartfix.commands.CartFixCommand;
import ru.moron.cartfix.listeners.CartListener;

public final class CartFix extends JavaPlugin {

    @Override
    public void onEnable() {
        saveDefaultConfig();
        getServer().getPluginManager().registerEvents(new CartListener(this), this);
        getCommand("cartfix").setExecutor(new CartFixCommand(this));
    }
}

//ахаха лол я себе имя плагина с пробелом сделала