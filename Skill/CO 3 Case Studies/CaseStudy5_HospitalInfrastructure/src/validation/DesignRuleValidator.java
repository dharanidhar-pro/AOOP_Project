package case5.validation;
import java.lang.reflect.Modifier;
public final class DesignRuleValidator {
    private DesignRuleValidator(){}
    public static void requireDomainService(Class<?> type){
        if(!type.isAnnotationPresent(DomainService.class))
            throw new IllegalStateException(type.getName()+" must be annotated @DomainService");
        if(!Modifier.isFinal(type.getModifiers()))
            throw new IllegalStateException(type.getName()+" must be final to satisfy this sample rule");
    }
}