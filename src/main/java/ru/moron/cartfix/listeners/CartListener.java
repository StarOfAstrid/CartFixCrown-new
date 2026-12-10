package ru.moron.cartfix.listeners;

import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.entity.minecart.ExplosiveMinecart;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityExplodeEvent;
import org.bukkit.event.entity.ExplosionPrimeEvent;
import ru.moron.cartfix.CartFix;

public class CartListener implements Listener {

    private final CartFix plugin;

    public CartListener(CartFix plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onCartExplode(ExplosionPrimeEvent event) {
        if (event.getEntity() instanceof ExplosiveMinecart) {
            float mult = (float) plugin.getConfig().getDouble("radius-multiplier", 0.6);
            event.setRadius(event.getRadius() * mult);
        }
    }

    @EventHandler
    public void onCartDamage(EntityDamageByEntityEvent event) {
        if (event.getDamager() instanceof ExplosiveMinecart && event.getEntity() instanceof Player player) {
            player.setNoDamageTicks(0);
            double mult = plugin.getConfig().getDouble("damage-multiplier", 1);
            event.setDamage(event.getDamage() * mult);
        }
    }

    @EventHandler
    public void onCartExplodeBlocks(EntityExplodeEvent event) {
        if (event.getEntity() instanceof ExplosiveMinecart cart) {
            boolean hasOtherCarts = false;
            for (Entity nearby : cart.getNearbyEntities(1.5, 1.5, 1.5)) {
                if (nearby instanceof ExplosiveMinecart && !nearby.isDead() && !nearby.equals(cart)) {
                    hasOtherCarts = true;
                    break;
                }
            }
            if (hasOtherCarts) {
                event.blockList().clear();
            }
        }
    }
}

//сука я ЗЕАБАЛАСЬ ПЕРЕПИСЫВАТЬ ЭТО
//клянусь я застрелюсь