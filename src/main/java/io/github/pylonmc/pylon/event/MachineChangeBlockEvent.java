package io.github.pylonmc.pylon.event;

import org.bukkit.block.Block;
import org.bukkit.event.Cancellable;
import org.bukkit.event.HandlerList;
import org.bukkit.event.block.BlockEvent;
import org.jetbrains.annotations.NotNull;

/**
 * Called before a machine breaks, places or drains a block other than itself. Paper's BlockBreakBlockEvent cannot be
 * cancelled, so without this event no plugin can stop a machine from digging into a claim.
 */
public class MachineChangeBlockEvent extends BlockEvent implements Cancellable {

    private static final HandlerList HANDLERS = new HandlerList();

    private final Block machine;
    private boolean cancelled;

    public MachineChangeBlockEvent(@NotNull Block block, @NotNull Block machine) {
        super(block);
        this.machine = machine;
    }

    /** Calls the event and returns whether the machine may change the block */
    public static boolean allowed(@NotNull Block block, @NotNull Block machine) {
        return new MachineChangeBlockEvent(block, machine).callEvent();
    }

    public @NotNull Block getMachine() {
        return machine;
    }

    @Override
    public boolean isCancelled() {
        return cancelled;
    }

    @Override
    public void setCancelled(boolean cancelled) {
        this.cancelled = cancelled;
    }

    @Override
    public @NotNull HandlerList getHandlers() {
        return HANDLERS;
    }

    public static @NotNull HandlerList getHandlerList() {
        return HANDLERS;
    }
}
