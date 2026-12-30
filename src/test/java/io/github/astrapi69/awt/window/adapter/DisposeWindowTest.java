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

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.awt.Dimension;
import java.awt.EventQueue;
import java.awt.Frame;
import java.awt.event.WindowEvent;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

/**
 * The unit test class for the class {@link DisposeWindow}
 */
class DisposeWindowTest
{

	private Frame frame;

	@BeforeEach
	void showAFrame() throws Exception
	{
		EventQueue.invokeAndWait(() -> {
			frame = new Frame("a window to dispose");
			frame.addWindowListener(new DisposeWindow());
			frame.setSize(new Dimension(400, 160));
			frame.setVisible(true);
		});
		assertTrue(frame.isShowing());
		assertTrue(frame.isDisplayable());
	}

	@AfterEach
	void disposeTheFrame() throws Exception
	{
		EventQueue.invokeAndWait(() -> frame.dispose());
	}

	/**
	 * Test method for {@link DisposeWindow#windowClosing(WindowEvent)} and
	 * {@link DisposeWindow#windowClosed(WindowEvent)}
	 */
	@DisplayName("the event of a window that closes hides the window and gives its resources back")
	@ParameterizedTest(name = "{0}")
	@CsvSource({ "windowClosing, " + WindowEvent.WINDOW_CLOSING,
			"windowClosed, " + WindowEvent.WINDOW_CLOSED })
	void hidesAndDisposesTheWindow(final String event, final int eventId) throws Exception
	{
		EventQueue.invokeAndWait(() -> frame.dispatchEvent(new WindowEvent(frame, eventId)));

		assertFalse(frame.isVisible());
		assertFalse(frame.isShowing());
		assertFalse(frame.isActive());
		assertFalse(frame.isDisplayable());
	}

}
