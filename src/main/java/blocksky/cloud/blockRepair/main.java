package blocksky.cloud.blockRepair;

import blocksky.cloud.blockRepair.commands.RepairCommand;
import org.bukkit.plugin.java.JavaPlugin;

public final class main extends JavaPlugin {

    @Override
    public void onEnable() {
        getCommand("repair").setExecutor(new RepairCommand());
    }

    @Override
    public void onDisable() {

    }
}
