
package org.carlmem.ctf.event;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.carlmem.ctf.model.GameEndType;
import org.jetbrains.annotations.NotNull;

@Getter
@Setter
@Builder
public class UpdateBossBarEvent extends Event {

    private static final HandlerList HANDLER_LIST = new HandlerList();

    @Override
    public @NotNull HandlerList getHandlers() {
        return HANDLER_LIST;
    }

    public static @NotNull HandlerList getHandlerList() {
        return HANDLER_LIST;
    }
}
