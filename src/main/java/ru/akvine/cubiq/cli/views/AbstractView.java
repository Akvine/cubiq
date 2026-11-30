package ru.akvine.cubiq.cli.views;

import org.apache.commons.collections4.CollectionUtils;
import ru.akvine.cubiq.exceptions.SerializeResponseException;

public abstract class AbstractView implements View {
    protected final StringBuilder sb = new StringBuilder();
    protected final String NEW_LINE = "\n";

    protected final void check(Object o) {
        if (o != null && CollectionUtils.isNotEmpty(getSupportsOnly()) && !getSupportsOnly().contains(o.getClass())) {
            String errorMessage = String.format(
                    "View [%s] supports serialize response only for result classes [%s]. Your class: %s",
                    getClass().getSimpleName(),
                    getSupportsOnly(),
                    o.getClass()
            );
            throw new SerializeResponseException(errorMessage);
        }
    }
}
