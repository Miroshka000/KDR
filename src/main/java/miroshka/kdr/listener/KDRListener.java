package miroshka.kdr.listener;

import miroshka.kdr.manager.KDRManager;
import org.allaymc.api.entity.damage.DamageContainer;
import org.allaymc.api.entity.interfaces.EntityPlayer;
import org.allaymc.api.eventbus.EventHandler;
import org.allaymc.api.eventbus.event.entity.EntityDieEvent;

public class KDRListener {
    private final KDRManager manager;

    public KDRListener(KDRManager manager) {
        this.manager = manager;
    }

    @EventHandler
    public void onEntityDie(EntityDieEvent event) {
        if (!(event.getEntity() instanceof EntityPlayer victim)) {
            return;
        }

        manager.addDeath(victim.getCommandSenderName());

        DamageContainer lastDamage = victim.getLastDamage();
        if (lastDamage != null && lastDamage.getAttacker() instanceof EntityPlayer killer) {
            manager.addKill(killer.getCommandSenderName());
        }
    }
}
