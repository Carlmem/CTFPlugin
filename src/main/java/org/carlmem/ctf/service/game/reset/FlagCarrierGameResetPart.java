package org.carlmem.ctf.service.game.reset;

import lombok.RequiredArgsConstructor;
import org.bukkit.Bukkit;
import org.bukkit.entity.Entity;
import org.carlmem.ctf.repository.FlagCarrierRepository;

import java.util.Optional;

@RequiredArgsConstructor
public class FlagCarrierGameResetPart implements GameResetPart {

    private final FlagCarrierRepository flagCarrierRepository;

    @Override
    public void reset() {
        this.flagCarrierRepository.getAll().forEach(entry -> {
            final var playerId = entry.getKey();
            final var flagCarrier = entry.getValue();

            this.flagCarrierRepository.remove(playerId);
            Optional.ofNullable(Bukkit.getEntity(flagCarrier.flagEntityId()))
                    .ifPresent(Entity::remove);
        });
    }
}
