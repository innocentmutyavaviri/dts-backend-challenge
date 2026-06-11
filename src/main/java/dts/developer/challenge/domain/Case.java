package dts.developer.challenge.domain;

import java.util.UUID;
import org.immutables.value.Value.Immutable;

@Immutable
public abstract class Case {
  public abstract UUID id();

  public abstract String title();

  public abstract String description();

  public abstract Status status();

  public abstract String dueDate();
}
