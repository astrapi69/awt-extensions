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
package io.github.astrapi69.awt.screen.position;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;

import java.util.stream.Stream;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.experimental.SuperBuilder;

/**
 * The unit test class for the class {@link ComponentPositionModel}
 */
class ComponentPositionModelTest
{

	/** The model every test starts from: four different values, so that none passes for another */
	private static ComponentPositionModel model()
	{
		return new ComponentPositionModel(640, 480, 12, 34);
	}

	private static void assertValues(final int width, final int height, final int xPosition,
		final int yPosition, final ComponentPositionModel actual)
	{
		assertEquals(width, actual.getWidth(), "width");
		assertEquals(height, actual.getHeight(), "height");
		assertEquals(xPosition, actual.getXPosition(), "x position");
		assertEquals(yPosition, actual.getYPosition(), "y position");
	}

	@Test
	@DisplayName("a model without values holds 0 for each of them")
	void aNewModel_holdsZeros()
	{
		assertValues(0, 0, 0, 0, new ComponentPositionModel());
		assertValues(0, 0, 0, 0, ComponentPositionModel.builder().build());
	}

	@Test
	@DisplayName("the constructor, the setters and the builder each put a value where it belongs")
	void everyWayToSetAValue_putsItWhereItBelongs()
	{
		assertValues(640, 480, 12, 34, model());

		ComponentPositionModel set = new ComponentPositionModel();
		set.setWidth(1);
		set.setHeight(2);
		set.setXPosition(3);
		set.setYPosition(4);
		assertValues(1, 2, 3, 4, set);

		assertValues(5, 6, 7, 8,
			ComponentPositionModel.builder().width(5).height(6).xPosition(7).yPosition(8).build());
	}

	@Test
	@DisplayName("toBuilder makes a second model, and a change there leaves the first one alone")
	void toBuilder_copiesTheValues()
	{
		ComponentPositionModel first = model();

		ComponentPositionModel copy = first.toBuilder().build();
		ComponentPositionModel wider = first.toBuilder().width(800).build();

		assertNotSame(first, copy);
		assertEquals(first, copy);
		assertValues(800, 480, 12, 34, wider);
		assertValues(640, 480, 12, 34, first);
	}

	static Stream<Arguments> modelsWithOneOtherValue()
	{
		return Stream.of(
			Arguments.of("another width", new ComponentPositionModel(641, 480, 12, 34)),
			Arguments.of("another height", new ComponentPositionModel(640, 481, 12, 34)),
			Arguments.of("another x position", new ComponentPositionModel(640, 480, 13, 34)),
			Arguments.of("another y position", new ComponentPositionModel(640, 480, 12, 35)));
	}

	@ParameterizedTest(name = "{0}")
	@MethodSource("modelsWithOneOtherValue")
	@DisplayName("two models are different when one value is")
	void oneOtherValue_makesTheModelsDifferent(final String name,
		final ComponentPositionModel other)
	{
		assertNotEquals(model(), other);
		assertNotEquals(model().hashCode(), other.hashCode());
	}

	@Test
	@DisplayName("two models with the same values are equal and have the same hash code")
	void theSameValues_makeTheModelsEqual()
	{
		ComponentPositionModel model = model();

		assertEquals(model, model);
		assertEquals(model, model());
		assertEquals(model.hashCode(), model().hashCode());
		assertNotEquals(model, null);
		assertNotEquals(model, "ComponentPositionModel");
	}

	@Test
	@DisplayName("the text form names each value")
	void toString_namesEachValue()
	{
		assertEquals("ComponentPositionModel(width=640, height=480, xPosition=12, yPosition=34)",
			model().toString());
		assertEquals(
			"ComponentPositionModel.ComponentPositionModelBuilder(width=640, height=480, xPosition=12, yPosition=34)",
			model().toBuilder().toString());
	}

	@Test
	@DisplayName("a subclass can extend the builder with Lombok, and is not equal to a plain model")
	void aSubclass_extendsTheBuilder()
	{
		NamedPosition named = NamedPosition.builder().width(640).height(480).xPosition(12)
			.yPosition(34).name("main window").build();

		assertValues(640, 480, 12, 34, named);
		NamedPosition copy = named.toBuilder().build();
		assertEquals(named, copy);
		assertEquals("main window", copy.getName());
		assertInstanceOf(NamedPosition.class, named.toBuilder().yPosition(35).build());
		assertNotEquals(model(), named);
		assertNotEquals(named, model());
	}

	/** A subclass as a consumer would write it */
	@Getter
	@EqualsAndHashCode(callSuper = true)
	@SuperBuilder(toBuilder = true)
	static class NamedPosition extends ComponentPositionModel
	{
		private final String name;
	}
}
