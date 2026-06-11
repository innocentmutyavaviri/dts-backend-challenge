package dts.developer.challenge.controller;

import dts.developer.challenge.domain.mappers.CoreToRestMapper;
import dts.developer.challenge.domain.mappers.RestToCoreMapper;
import dts.developer.challenge.dto.CaseRequest;
import dts.developer.challenge.dto.CaseWorkerResponse;
import dts.developer.challenge.service.CaseService;
import java.util.List;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/caseworkers")
public class CaseWorkController {

  private final CaseService service;
  private final CoreToRestMapper coreToRestMapper;
  private final RestToCoreMapper restToCoreMapper;

  public CaseWorkController(
      final CaseService service,
      final CoreToRestMapper coreToRestMapper,
      final RestToCoreMapper restToCoreMapper) {
    this.service = service;
    this.coreToRestMapper = coreToRestMapper;
    this.restToCoreMapper = restToCoreMapper;
  }

  @GetMapping("/{caseNumber}")
  @ResponseStatus(HttpStatus.OK)
  public ResponseEntity<CaseWorkerResponse> fetchCaseWorkById(@PathVariable final UUID caseNumber) {
    return service
        .fetchCase(caseNumber)
        .map(coreToRestMapper::toDto)
        .map(ResponseEntity::ok)
        .orElseGet(() -> ResponseEntity.notFound().build());
  }

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public ResponseEntity<CaseWorkerResponse> createCaseWork(
      @RequestBody final CaseRequest caseRequest) {
    return service
        .addCase(caseRequest)
        .map(coreToRestMapper::toDto)
        .map(ResponseEntity::ok)
        .orElseGet(() -> ResponseEntity.notFound().build());
  }

  @PutMapping("/{caseNumber}")
  @ResponseStatus(HttpStatus.CREATED)
  public String updateCaseWork(
      @PathVariable final UUID caseNumber, @RequestBody final CaseRequest request) {

    var updatedCaseWork =
        service.updateCaseWork(caseNumber, restToCoreMapper.toDomain(request, caseNumber));

    if (updatedCaseWork) {
      return "Case Work Successfully Created!";
    }
    return "Failed to create Case Work Record, check logs for exception!";
  }

  @DeleteMapping("/{caseNumber}")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  public ResponseEntity<Void> deleteCaseWork(@PathVariable final UUID caseNumber) {

    boolean deleted = service.deleteCase(caseNumber);

    if (deleted) {
      return ResponseEntity.noContent().build();
    }
    return ResponseEntity.notFound().build();
  }

  @GetMapping
  @ResponseStatus(HttpStatus.OK)
  public ResponseEntity<List<CaseWorkerResponse>> getAllCaseWorks() {
    var caseWorks = service.getAllCaseWorks().stream().map(coreToRestMapper::toDto).toList();

    return ResponseEntity.ok(caseWorks);
  }
}
