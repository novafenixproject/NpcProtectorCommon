package novafenixproject.npcprotector.common;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

public enum NpcProtectorEntities {
    GUARDA_OSINF(GuardaOsinfEntity::new);

    public final String IDENTIFIER;
    private EntityType<? extends NpcProtectorEntity> entityType;
    private final EntityType.EntityFactory<? extends NpcProtectorEntity> ENTITY_FACTORY;
    <T extends NpcProtectorEntity> NpcProtectorEntities(EntityType.EntityFactory<T> entityFactory) {
        this.ENTITY_FACTORY = entityFactory;
        this.IDENTIFIER = name().toLowerCase();
    }
    private void registerEntity() {
        this.entityType = Registry.register(
                BuiltInRegistries.ENTITY_TYPE,
                ResourceLocation.fromNamespaceAndPath(Global.NAMESPACE,IDENTIFIER),
                EntityType.Builder.of(this.ENTITY_FACTORY,MobCategory.CREATURE)
                        .sized(0.6f,1.95f)
                        .clientTrackingRange(64)
                        .build(IDENTIFIER)
        );
    }
    //metodos getters
    public EntityType<? extends NpcProtectorEntity> getEntityType() {
        return this.entityType;
    }
    public static void initialize(){
        for(NpcProtectorEntities entity : values()){
            entity.registerEntity();
        }
    }
}
