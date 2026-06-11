package dts.developer.challenge.repository;

import dts.developer.challenge.domain.Case;
import dts.developer.challenge.domain.ImmutableCase;
import dts.developer.challenge.domain.Status;
import dts.developer.challenge.dto.CaseRequest;
import dts.developer.challenge.repository.mappers.CaseRowMapper;
import io.vavr.control.Try;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.support.DataAccessUtils;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class CaseDao implements RepositoryFacade {

  private final NamedParameterJdbcTemplate jdbcTemplate;
  private final CaseRowMapper caseRowMapper;

  private static final Logger LOGGER = LoggerFactory.getLogger(CaseDao.class);
  private static final String CASE_ID = "id";
  private static final String TITLE = "title";
  private static final String DESCRIPTION = "description";
  private static final String STATUS = "status";
  private static final String DUE_DATE = "due_date";

  private static final String INSERT_CASE_WORK =
      String.format(
          "INSERT INTO t_case_worker (id,title,description,status,due_date)"
              + "VALUES(:%1$s,:%2$s,:%3$s,:%4$s,:%5$s)",
          CASE_ID, TITLE, DESCRIPTION, STATUS, DUE_DATE);
  private static final String SELECT_CASE_BY_CASE_NUMBER =
      String.format(
          "SELECT id,title,description,status,due_date FROM t_case_worker WHERE id = :%1$s",
          CASE_ID);
  private static final String UPDATE_CASE_WORK =
      String.format(
          "UPDATE t_case_worker SET title = :%2$s, description = :%3$s, status = :%4$s, due_date = :%5$s "
              + "WHERE id = :%1$s",
          CASE_ID, TITLE, DESCRIPTION, STATUS, DUE_DATE);

  private static final String DELETE_CASE_WORK =
      String.format("DELETE FROM t_case_worker WHERE id = :%1$s", CASE_ID);

  private static final String SELECT_ALL_CASE_WORKS =
      String.format("SELECT id,title,description,status,due_date FROM t_case_worker");

  public CaseDao(final NamedParameterJdbcTemplate jdbcTemplate, final CaseRowMapper caseRowMapper) {
    this.jdbcTemplate = jdbcTemplate;
    this.caseRowMapper = caseRowMapper;
  }

  @Override
  public Optional<Case> existsById(final UUID caseNumber) {

    final var sqlParameterSource = new MapSqlParameterSource(CASE_ID, caseNumber);

    return Try.of(
            () ->
                DataAccessUtils.singleResult(
                    jdbcTemplate.query(
                        SELECT_CASE_BY_CASE_NUMBER, sqlParameterSource, caseRowMapper)))
        .toJavaOptional();
  }

  @Override
  public boolean updateCase(Case caseRequest) {
    final var sqlParameterSource =
        new MapSqlParameterSource(CASE_ID, caseRequest.id())
            .addValue(TITLE, caseRequest.title())
            .addValue(DESCRIPTION, caseRequest.description())
            .addValue(STATUS, Status.APPROVED.name())
            .addValue(DUE_DATE, caseRequest.dueDate());
    LOGGER.info("Updated case work with case id: {}", caseRequest.id());
    return jdbcTemplate.update(UPDATE_CASE_WORK, sqlParameterSource) > 0;
  }

  @Override
  public Optional<Case> insertCase(final UUID caseNumber, final CaseRequest caseRequest) {

    final var sqlParameterSource =
        new MapSqlParameterSource(CASE_ID, caseNumber)
            .addValue(TITLE, caseRequest.title())
            .addValue(DESCRIPTION, caseRequest.description())
            .addValue(STATUS, Status.PENDING.name())
            .addValue(DUE_DATE, caseRequest.dueDate());
    LOGGER.info("Saved case work with case id: {}", caseNumber);
    var insertRow = jdbcTemplate.update(INSERT_CASE_WORK, sqlParameterSource);

    if (insertRow > 0) {
      return buildCaseWork(caseNumber, caseRequest);
    }
    return Optional.empty();
  }

  @Override
  public boolean deleteCase(final UUID caseNumber) {
    final var sqlParameterSource = new MapSqlParameterSource(CASE_ID, caseNumber);
    LOGGER.info("Deleted case work with case id: {}", caseNumber);
    return jdbcTemplate.update(DELETE_CASE_WORK, sqlParameterSource) > 0;
  }

  @Override
  public List<Case> getAllCaseWorks() {
    return jdbcTemplate.query(SELECT_ALL_CASE_WORKS, caseRowMapper);
  }

  private static Optional<Case> buildCaseWork(
      final UUID caseNumber, final CaseRequest caseRequest) {
    return Optional.of(
        ImmutableCase.builder()
            .id(caseNumber)
            .title(caseRequest.title())
            .description(caseRequest.description())
            .status(Status.PENDING)
            .dueDate(caseRequest.dueDate())
            .build());
  }
}
