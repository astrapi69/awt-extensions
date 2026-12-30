/**
 * The MIT License
 *
 * Copyright (C) 2022 Asterios Raptis
 *
 * Permission is hereby granted, free of charge, to any person obtaining
 * a copy of this software and associated documentation files (the
 * "Software"), to deal in the Software without restriction, including
 * without limitation the rights to use, copy, modify, merge, publish,
 * distribute, sublicense, and/or sell copies of the Software, and to
 * permit persons to whom the Software is furnished to do so, subject to
 * the following conditions:
 *
 * The above copyright notice and this permission notice shall be
 * included in all copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND,
 * EXPRESS OR IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF
 * MERCHANTABILITY, FITNESS FOR A PARTICULAR PURPOSE AND
 * NONINFRINGEMENT. IN NO EVENT SHALL THE AUTHORS OR COPYRIGHT HOLDERS BE
 * LIABLE FOR ANY CLAIM, DAMAGES OR OTHER LIABILITY, WHETHER IN AN ACTION
 * OF CONTRACT, TORT OR OTHERWISE, ARISING FROM, OUT OF OR IN CONNECTION
 * WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE SOFTWARE.
 */
package io.github.astrapi69.awt.window.adapter;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.awt.EventQueue;
import java.awt.Frame;
import java.awt.event.WindowEvent;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.concurrent.TimeUnit;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

/**
 * The unit test class for the class {@link CloseWindow}. It ends the JVM, so the events that do it
 * run in a JVM of their own
 */
class CloseWindowTest
{

	/** The exit code of a JVM that {@link CloseWindow} did not end */
	private static final int STILL_RUNNING = 3;

	/** An application whose window gets the event with the id in the first argument */
	static class ApplicationWithOneWindow
	{
		public static void main(final String[] args)
		{
			final Frame frame = new Frame("the window of an application");
			frame.addWindowListener(new CloseWindow());
			frame.dispatchEvent(new WindowEvent(frame, Integer.parseInt(args[0])));
			System.exit(STILL_RUNNING);
		}
	}

	/**
	 * Test method for {@link CloseWindow#windowClosing(WindowEvent)} and
	 * {@link CloseWindow#windowClosed(WindowEvent)}
	 */
	@DisplayName("the event of a window that closes ends the application, any other leaves it running")
	@ParameterizedTest(name = "{0}")
	@CsvSource({ "windowClosing, " + WindowEvent.WINDOW_CLOSING + ", 0",
			"windowClosed, " + WindowEvent.WINDOW_CLOSED + ", 0",
			"windowIconified, " + WindowEvent.WINDOW_ICONIFIED + ", " + STILL_RUNNING })
	void endsTheApplicationWithItsWindow(final String event, final int eventId,
		final int expectedExitCode, @TempDir final Path directory) throws Exception
	{
		final File output = directory.resolve("output.txt").toFile();
		final Process application = new ProcessBuilder(
			Path.of(System.getProperty("java.home"), "bin", "java").toString(), "-cp",
			System.getProperty("java.class.path"), ApplicationWithOneWindow.class.getName(),
			String.valueOf(eventId)).redirectErrorStream(true).redirectOutput(output).start();
		try
		{
			assertTrue(application.waitFor(60, TimeUnit.SECONDS), "the application still runs");
			assertEquals(expectedExitCode, application.exitValue(),
				() -> contentOf(output.toPath()));
		}
		finally
		{
			application.destroyForcibly();
		}
	}

	/**
	 * Test method for {@link CloseWindow#CloseWindow()}
	 */
	@Test
	@DisplayName("a window that is only iconified stays as it is")
	void leavesAWindowAloneThatDoesNotClose() throws Exception
	{
		EventQueue.invokeAndWait(() -> {
			final Frame frame = new Frame("a window that stays");
			final CloseWindow closeWindow = new CloseWindow();
			frame.addWindowListener(closeWindow);
			frame.pack();
			frame.dispatchEvent(new WindowEvent(frame, WindowEvent.WINDOW_ICONIFIED));
			final boolean displayable = frame.isDisplayable();
			// the window that is disposed tells its listeners that it closed, which would end this
			// JVM
			frame.removeWindowListener(closeWindow);
			frame.dispose();
			assertTrue(displayable);
		});
	}

	private static String contentOf(final Path output)
	{
		try
		{
			return Files.readString(output);
		}
		catch (final IOException exception)
		{
			return exception.toString();
		}
	}

}
