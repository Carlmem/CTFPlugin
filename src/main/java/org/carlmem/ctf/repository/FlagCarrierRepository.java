package org.carlmem.ctf.repository;

import org.carlmem.ctf.model.FlagCarrier;

import javax.annotation.Nullable;
import java.util.Collection;
import java.util.Map;
import java.util.UUID;

public interface FlagCarrierRepository {

    @Nullable
    FlagCarrier getFlagCarrier(UUID playerId);

    void add(UUID playerId, FlagCarrier flagCarrier);

    void remove(UUID playerId);

    Collection<Map.Entry<UUID, FlagCarrier>> getAll();
}
