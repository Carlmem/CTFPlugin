package org.carlmem.ctf.repository;

import org.carlmem.ctf.model.FlagCarrier;
import org.jetbrains.annotations.Nullable;

import java.util.*;

public class FlagCarrierRepositoryImpl implements FlagCarrierRepository {

    private final Map<UUID, FlagCarrier> flagCarriers = new HashMap<>();

    @Override
    public @Nullable FlagCarrier getFlagCarrier(UUID playerId) {
        return this.flagCarriers.get(playerId);
    }

    @Override
    public void add(UUID playerId, FlagCarrier flagCarrier) {
        this.flagCarriers.put(playerId, flagCarrier);
    }

    @Override
    public void remove(UUID playerId) {
        this.flagCarriers.remove(playerId);
    }

    @Override
    public Collection<Map.Entry<UUID, FlagCarrier>> getAll() {
        return new ArrayList<>(this.flagCarriers.entrySet());
    }
}
