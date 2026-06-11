package dts.developer.challenge.service;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.mockito.Mockito.*;

import dts.developer.challenge.domain.Case;
import dts.developer.challenge.domain.ImmutableCase;
import dts.developer.challenge.domain.Status;
import dts.developer.challenge.dto.CaseRequest;
import dts.developer.challenge.repository.RepositoryFacade;
import java.util.Optional;
import java.util.UUID;
import java.util.function.Supplier;
import org.junit.jupiter.api.Test;

class CaseServiceTest {

  private RepositoryFacade repositoryFacade = mock(RepositoryFacade.class);
  private Supplier<UUID> orderSupplierId = mock(Supplier.class);
  private CaseService caseService = new CaseService(repositoryFacade, orderSupplierId);

  @Test
  void shouldAddCaseWork() {
    UUID caseId = UUID.fromString("7058420a-cf7b-4d33-99e0-dabc0b10cc99");
    CaseRequest caseRequest = new CaseRequest("Test Title", "Test Description", "2026-06-01");
    Case expectedCase = getExpectedCase(caseId);

    when(orderSupplierId.get()).thenReturn(caseId);
    when(repositoryFacade.insertCase(caseId, caseRequest)).thenReturn(Optional.of(expectedCase));

    Optional<Case> result = caseService.addCase(caseRequest);

    assertThat(result).isPresent();
    assertThat(expectedCase).isEqualTo(result.get());
    verify(repositoryFacade).insertCase(caseId, caseRequest);
  }

  @Test
  void shouldFetchCaseWork() {
    UUID caseId = UUID.fromString("7058420a-cf7b-4d33-99e0-dabc0b10cc99");
    Case expectedCase = getExpectedCase(caseId);

    when(repositoryFacade.existsById(caseId)).thenReturn(Optional.of(expectedCase));

    Optional<Case> result = caseService.fetchCase(caseId);

    assertThat(result).isPresent();
    assertThat(expectedCase).isEqualTo(result.get());
    verify(repositoryFacade).existsById(caseId);
  }

  @Test
  void shouldNotUpdateCaseWorkWhenCaseWorkDoesNotExist() {
    UUID caseId = UUID.fromString("7058420a-cf7b-4d33-99e0-dabc0b10cc99");
    Case caseWorkToUpdate = getExpectedCase(caseId);

    when(repositoryFacade.existsById(caseId)).thenReturn(Optional.empty());

    boolean result = caseService.updateCaseWork(caseId, caseWorkToUpdate);

    assertThat(result).isFalse();
    verify(repositoryFacade).existsById(caseId);
    verify(repositoryFacade, never()).updateCase(any());
  }

  @Test
  void shouldUpdateCaseWork() {
    UUID caseId = UUID.fromString("7058420a-cf7b-4d33-99e0-dabc0b10cc99");
    Case caseWorkToUpdate = getExpectedCase(caseId);

    when(repositoryFacade.existsById(caseId)).thenReturn(Optional.of(caseWorkToUpdate));
    when(repositoryFacade.updateCase(caseWorkToUpdate)).thenReturn(true);

    boolean result = caseService.updateCaseWork(caseId, caseWorkToUpdate);

    assertThat(result).isTrue();
    verify(repositoryFacade).existsById(caseId);
    verify(repositoryFacade).updateCase(caseWorkToUpdate);
  }

  private static ImmutableCase getExpectedCase(UUID caseId) {
    return ImmutableCase.builder()
        .id(caseId)
        .title("Test Title")
        .description("Test Description")
        .status(Status.PENDING)
        .dueDate("2026-06-01")
        .build();
  }
}
