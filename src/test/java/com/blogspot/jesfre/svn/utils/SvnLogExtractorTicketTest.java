package com.blogspot.jesfre.svn.utils;

import static org.junit.Assert.assertEquals;

import java.io.File;
import java.lang.reflect.Method;
import java.util.List;

import org.junit.Test;

public class SvnLogExtractorTicketTest {

	@Test
	public void extractsTicketFromSingleWordComment() throws Exception {
		String logEntries = "------------------------------------------------------------------------\n"
				+ "r123 | alice | 2024-01-01 10:00:00 +0000 (Mon, 01 Jan 2024) | 1 line\n"
				+ "\n"
				+ "PROJ-42\n"
				+ "------------------------------------------------------------------------\n";
		SvnLogExtractor extractor = new SvnLogExtractor(new File(".").getAbsolutePath(), new File(".").getAbsolutePath());
		Method readLogs = SvnLogExtractor.class.getDeclaredMethod("readLogs",
				String.class, String.class, String.class, String.class);
		readLogs.setAccessible(true);
		@SuppressWarnings("unchecked")
		List<SvnLog> logs = (List<SvnLog>) readLogs.invoke(extractor, "dir/MyClass.java", "MyClass.java", null, logEntries);

		assertEquals(1, logs.size());
		assertEquals("PROJ-42", logs.get(0).getTicket());
		assertEquals("PROJ-42", logs.get(0).getComment());
	}

	@Test
	public void extractsTicketBeforeSpaceFromCommentWithText() throws Exception {
		String logEntries = "------------------------------------------------------------------------\n"
				+ "r124 | bob | 2024-01-02 11:00:00 +0000 (Tue, 02 Jan 2024) | 1 line\n"
				+ "\n"
				+ "PROJ-43 fix the bug\n"
				+ "------------------------------------------------------------------------\n";
		SvnLogExtractor extractor = new SvnLogExtractor(new File(".").getAbsolutePath(), new File(".").getAbsolutePath());
		Method readLogs = SvnLogExtractor.class.getDeclaredMethod("readLogs",
				String.class, String.class, String.class, String.class);
		readLogs.setAccessible(true);
		@SuppressWarnings("unchecked")
		List<SvnLog> logs = (List<SvnLog>) readLogs.invoke(extractor, "dir/MyClass.java", "MyClass.java", null, logEntries);

		assertEquals(1, logs.size());
		assertEquals("PROJ-43", logs.get(0).getTicket());
	}
}
