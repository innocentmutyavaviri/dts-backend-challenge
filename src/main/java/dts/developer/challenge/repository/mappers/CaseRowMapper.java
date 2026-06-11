package dts.developer.challenge.repository.mappers;

import dts.developer.challenge.domain.Case;
import dts.developer.challenge.domain.ImmutableCase;
import dts.developer.challenge.domain.Status;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.UUID;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;

@Component
public class CaseRowMapper implements RowMapper<Case> {

  private static final String CASE_ID = "id";
  private static final String TITLE = "title";
  private static final String DESCRIPTION = "description";
  private static final String STATUS = "status";
  private static final String DUE_DATE = "due_date";

  @Override
  public Case mapRow(ResultSet rs, int rowNum) throws SQLException {
    return ImmutableCase.builder()
        .id(UUID.fromString(rs.getString(CASE_ID)))
        .title(rs.getString(TITLE))
        .description(rs.getString(DESCRIPTION))
        .status(Status.valueOf(rs.getString(STATUS)))
        .dueDate(rs.getString(DUE_DATE))
        .build();
  }
}
