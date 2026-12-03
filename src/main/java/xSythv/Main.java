package xSythv;


import org.bukkit.plugin.java.JavaPlugin;
import xSythv.commands.flyCmd;

public final class Main extends JavaPlugin {

    @Override
    public void onEnable() {
        this.getCommand("fly").setExecutor(new flyCmd());
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}
