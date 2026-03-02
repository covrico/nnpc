package yaluv.nnpc;

import com.comphenix.protocol.PacketType;
import com.comphenix.protocol.events.ListenerPriority;
import com.comphenix.protocol.events.PacketAdapter;
import com.comphenix.protocol.events.PacketEvent;

public class PieChartBlocker extends PacketAdapter {

    public PieChartBlocker(NNPC plugin) {
        super(plugin, ListenerPriority.HIGHEST,
                PacketType.Play.Client.DEBUG_SAMPLE_SUBSCRIPTION);
    }

    @Override
    public void onPacketReceiving(PacketEvent event) {
        event.setCancelled(true);
    }
}