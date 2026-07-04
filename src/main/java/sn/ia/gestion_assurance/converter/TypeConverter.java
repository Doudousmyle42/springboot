package sn.ia.gestion_assurance.converter;

import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;
import sn.ia.gestion_assurance.entity.Type;
import sn.ia.gestion_assurance.repository.TypeRepository;

/**
 * Convertit l'ID envoyé par le <select> HTML en objet Type.
 * Spring MVC l'utilise automatiquement lors du @ModelAttribute.
 */
@Component
public class TypeConverter implements Converter<String, Type> {

    private final TypeRepository typeRepository;

    public TypeConverter(TypeRepository typeRepository) {
        this.typeRepository = typeRepository;
    }

    @Override
    public Type convert(String id) {
        if (id == null || id.isBlank()) return null;
        return typeRepository.findById(Long.parseLong(id)).orElse(null);
    }
}
