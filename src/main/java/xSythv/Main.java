package xSythv;

import org.bukkit.command.PluginCommand;
import org.bukkit.plugin.java.JavaPlugin;
import xSythv.commands.flyCmd;

public final class Main extends JavaPlugin {

    @Override
    public void onEnable() {
        PluginCommand fly = getCommand("fly");
        assert fly != null;
        fly.setExecutor(new flyCmd());
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}
