package yaluv.nnpc;

import com.comphenix.protocol.ProtocolLibrary;
import com.comphenix.protocol.ProtocolManager;
import org.bukkit.plugin.java.JavaPlugin;

public class NNPC extends JavaPlugin {

    private ProtocolManager protocolManager;

    @Override
    public void onEnable() {
        if (getServer().getPluginManager().getPlugin("ProtocolLib") == null) {
            getLogger().severe("ProtocolLib is required. Disabling.");
            getServer().getPluginManager().disablePlugin(this);
            return;
        }

        protocolManager = ProtocolLibrary.getProtocolManager();
        protocolManager.addPacketListener(new PieChartBlocker(this));
        getLogger().info("NNPC active. Pie chart blocked.");
    }

    @Override
    public void onDisable() {
        getLogger().info("NNPC disabled.");
    }
}