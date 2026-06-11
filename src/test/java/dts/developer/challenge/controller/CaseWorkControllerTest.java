package dts.developer.challenge.controller;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.mockito.Mockito.when;

import dts.developer.challenge.domain.Case;
import dts.developer.challenge.domain.ImmutableCase;
import dts.developer.challenge.domain.Status;
import dts.developer.challenge.domain.mappers.CoreToRestMapper;
import dts.developer.challenge.domain.mappers.RestToCoreMapper;
import dts.developer.challenge.dto.CaseRequest;
import dts.developer.challenge.dto.CaseWorkerResponse;
import dts.developer.challenge.dto.CaseWorkerResponseBuilder;
import dts.developer.challenge.service.CaseService;
import java.util.Optional;
import java.util.UUID;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;

@ExtendWith(MockitoExtension.class)
class CaseWorkControllerTest {

  @Mock private CaseService service;

  @Mock private CoreToRestMapper coreToRestMapper;

  @Mock private RestToCoreMapper restToCoreMapper;

  @InjectMocks private CaseWorkController controller;

  @Test
  void shouldUpdateCaseWorkerSuccessfully() {

    UUID caseNumber = UUID.fromString("123e4567-e89b-12d3-a456-426614174000");

    CaseRequest request = new CaseRequest("TEST", "TEST CASE WORK", "01-06-2026");

    Case updatedCaseWork =
        ImmutableCase.builder()
            .id(caseNumber)
            .title("Test Title")
            .description("Test Description")
            .status(Status.PENDING)
            .dueDate("2026-06-02")
            .build();

    when(service.updateCaseWork(caseNumber, updatedCaseWork)).thenReturn(true);

    when(restToCoreMapper.toDomain(request, caseNumber)).thenReturn(updatedCaseWork);

    String result = controller.updateCaseWork(caseNumber, request);

    Assertions.assertThat(result).isNotEmpty();
    Assertions.assertThat(result).containsIgnoringCase("Case Work Successfully Created!");
  }

  @Test
  void shouldCreateCaseWorkerSuccessfully() {

    UUID caseNumber = UUID.fromString("123e4567-e89b-12d3-a456-426614174000");

    CaseRequest request = new CaseRequest("Test Title", "Test Description", "01-06-2026");

    Case updatedCaseWork =
        ImmutableCase.builder()
            .id(caseNumber)
            .title("Test Title")
            .description("Test Description")
            .status(Status.PENDING)
            .dueDate("01-06-2026")
            .build();

    CaseWorkerResponse response =
        new CaseWorkerResponseBuilder()
            .caseNumber(caseNumber)
            .title("Test Title")
            .description("Test Description")
            .status(Status.PENDING.name())
            .dueDate("01-06-2026")
            .build();

    when(service.addCase(request)).thenReturn(Optional.of(updatedCaseWork));
    when(coreToRestMapper.toDto(updatedCaseWork)).thenReturn(response);

    ResponseEntity<CaseWorkerResponse> result = controller.createCaseWork(request);

    assertThat(result).isNotNull();
    assertThat(result).isEqualTo(ResponseEntity.ok(response));
  }

  @Test
  void shouldFetchCaseWork() {
    UUID caseNumber = UUID.fromString("123e4567-e89b-12d3-a456-426614174000");

    Case caseWork =
        ImmutableCase.builder()
            .id(caseNumber)
            .title("Test Title")
            .description("Test Description")
            .status(Status.PENDING)
            .dueDate("01-06-2026")
            .build();

    CaseWorkerResponse response =
        new CaseWorkerResponseBuilder()
            .caseNumber(caseNumber)
            .title("Test Title")
            .description("Test Description")
            .status(Status.PENDING.name())
            .dueDate("01-06-2026")
            .build();

    when(service.fetchCase(caseNumber)).thenReturn(Optional.of(caseWork));
    when(coreToRestMapper.toDto(caseWork)).thenReturn(response);

    ResponseEntity<CaseWorkerResponse> result = controller.fetchCaseWorkById(caseNumber);

    assertThat(result).isNotNull();
    assertThat(result).isEqualTo(ResponseEntity.ok(response));
  }
}
