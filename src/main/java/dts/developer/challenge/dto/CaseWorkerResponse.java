package dts.developer.challenge.dto;

import java.util.UUID;
import org.immutables.value.Value;

@Value.Builder
public record CaseWorkerResponse(
    UUID caseNumber, String title, String description, String status, String dueDate) {}
