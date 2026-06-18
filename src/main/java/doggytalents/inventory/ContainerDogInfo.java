package doggytalents.inventory;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.Container;

import doggytalents.entity.EntityDog;

/**
 * Slotless server-side container for the dog info GUI (GUI_ID_DOGGY).
 *
 * The dog info screen ({@code GuiDogInfo}) carries no inventory, so historically
 * {@code getServerGuiElement} returned {@code null} for it. On a dedicated server
 * FML's {@code openGui} only sends the open-GUI packet to the client when the
 * server-side element is non-null, so the screen silently failed to open in
 * multiplayer while working in single-player (integrated server). Returning this
 * empty container makes the server send the packet; the client still builds the
 * real {@code GuiDogInfo}.
 */
public class ContainerDogInfo extends Container {

    private final EntityDog dog;

    public ContainerDogInfo(EntityPlayer player, EntityDog dog) {
        this.dog = dog;
    }

    @Override
    public boolean canInteractWith(EntityPlayer player) {
        return this.dog != null && this.dog.isEntityAlive() && this.dog.getDistanceToEntity(player) < 8.0F;
    }
}
