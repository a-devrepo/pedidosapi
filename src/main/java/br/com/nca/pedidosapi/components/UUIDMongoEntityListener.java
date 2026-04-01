package br.com.nca.pedidosapi.components;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.event.AbstractMongoEventListener;
import org.springframework.data.mongodb.core.mapping.event.BeforeConvertEvent;
import org.springframework.stereotype.Component;
import org.springframework.util.ReflectionUtils;

import java.util.UUID;

@Component
public class UUIDMongoEntityListener extends AbstractMongoEventListener<Object> {

    @Override
    public void onBeforeConvert(BeforeConvertEvent<Object> event) {
        Object entity = event.getSource();

        // Usa reflexão para encontrar o campo anotado com @Id
        ReflectionUtils.doWithFields(entity.getClass(), field -> {
            if (field.isAnnotationPresent(Id.class) && field.getType().equals(UUID.class)) {
                field.setAccessible(true);
                if (field.get(entity) == null) {
                    field.set(entity, UUID.randomUUID());
                }
            }
        });
    }
}
