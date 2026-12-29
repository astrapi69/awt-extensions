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

/**
 * The class {@link ComponentPositionModel} holds the information from the position of a component
 */
public class ComponentPositionModel
{

	/** The width of the component */
	private int width;

	/** The height of the component */
	private int height;

	/** The x position of the component */
	private int xPosition;

	/** The y position of the component */
	private int yPosition;

	/**
	 * Instantiates a new {@link ComponentPositionModel} with every value 0
	 */
	public ComponentPositionModel()
	{
	}

	/**
	 * Instantiates a new {@link ComponentPositionModel}
	 *
	 * @param width
	 *            the width of the component
	 * @param height
	 *            the height of the component
	 * @param xPosition
	 *            the x position of the component
	 * @param yPosition
	 *            the y position of the component
	 */
	public ComponentPositionModel(final int width, final int height, final int xPosition,
		final int yPosition)
	{
		this.width = width;
		this.height = height;
		this.xPosition = xPosition;
		this.yPosition = yPosition;
	}

	/**
	 * Instantiates a new {@link ComponentPositionModel} with the values of the given builder
	 *
	 * @param builder
	 *            the builder that holds the values
	 */
	protected ComponentPositionModel(final ComponentPositionModelBuilder<?, ?> builder)
	{
		this.width = builder.width;
		this.height = builder.height;
		this.xPosition = builder.xPosition;
		this.yPosition = builder.yPosition;
	}

	/**
	 * Creates a builder with every value 0
	 *
	 * @return the new builder
	 */
	public static ComponentPositionModelBuilder<?, ?> builder()
	{
		return new ComponentPositionModelBuilderImpl();
	}

	/**
	 * Creates a builder that holds the values of this object
	 *
	 * @return the new builder
	 */
	public ComponentPositionModelBuilder<?, ?> toBuilder()
	{
		return new ComponentPositionModelBuilderImpl().$fillValuesFrom(this);
	}

	/**
	 * Gets the width of the component
	 *
	 * @return the width of the component
	 */
	public int getWidth()
	{
		return this.width;
	}

	/**
	 * Gets the height of the component
	 *
	 * @return the height of the component
	 */
	public int getHeight()
	{
		return this.height;
	}

	/**
	 * Gets the x position of the component
	 *
	 * @return the x position of the component
	 */
	public int getXPosition()
	{
		return this.xPosition;
	}

	/**
	 * Gets the y position of the component
	 *
	 * @return the y position of the component
	 */
	public int getYPosition()
	{
		return this.yPosition;
	}

	/**
	 * Sets the width of the component
	 *
	 * @param width
	 *            the width of the component
	 */
	public void setWidth(final int width)
	{
		this.width = width;
	}

	/**
	 * Sets the height of the component
	 *
	 * @param height
	 *            the height of the component
	 */
	public void setHeight(final int height)
	{
		this.height = height;
	}

	/**
	 * Sets the x position of the component
	 *
	 * @param xPosition
	 *            the x position of the component
	 */
	public void setXPosition(final int xPosition)
	{
		this.xPosition = xPosition;
	}

	/**
	 * Sets the y position of the component
	 *
	 * @param yPosition
	 *            the y position of the component
	 */
	public void setYPosition(final int yPosition)
	{
		this.yPosition = yPosition;
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public boolean equals(final Object o)
	{
		if (o == this)
		{
			return true;
		}
		if (!(o instanceof ComponentPositionModel))
		{
			return false;
		}
		final ComponentPositionModel other = (ComponentPositionModel)o;
		return other.canEqual(this) && this.getWidth() == other.getWidth()
			&& this.getHeight() == other.getHeight() && this.getXPosition() == other.getXPosition()
			&& this.getYPosition() == other.getYPosition();
	}

	/**
	 * Tells if the given object may be equal to this one. A subclass that compares more than this
	 * class overrides it, so that neither of the two is equal to the other
	 *
	 * @param other
	 *            the object to compare with
	 * @return true if the given object is a {@link ComponentPositionModel}
	 */
	protected boolean canEqual(final Object other)
	{
		return other instanceof ComponentPositionModel;
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public int hashCode()
	{
		final int prime = 59;
		int hashCode = 1;
		hashCode = hashCode * prime + this.getWidth();
		hashCode = hashCode * prime + this.getHeight();
		hashCode = hashCode * prime + this.getXPosition();
		hashCode = hashCode * prime + this.getYPosition();
		return hashCode;
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public String toString()
	{
		return "ComponentPositionModel(width=" + this.getWidth() + ", height=" + this.getHeight()
			+ ", xPosition=" + this.getXPosition() + ", yPosition=" + this.getYPosition() + ")";
	}

	/**
	 * The builder for a {@link ComponentPositionModel}, which a subclass can extend
	 *
	 * @param <C>
	 *            the type of the object to build
	 * @param <B>
	 *            the type of the builder
	 */
	public abstract static class ComponentPositionModelBuilder<C extends ComponentPositionModel, B extends ComponentPositionModelBuilder<C, B>>
	{

		/** The width of the component */
		private int width;

		/** The height of the component */
		private int height;

		/** The x position of the component */
		private int xPosition;

		/** The y position of the component */
		private int yPosition;

		/**
		 * Instantiates a new {@link ComponentPositionModelBuilder} with every value 0
		 */
		public ComponentPositionModelBuilder()
		{
		}

		/**
		 * Takes the values of the given object. The name is the one Lombok gives this method, since
		 * the builder that Lombok makes for a subclass calls it
		 *
		 * @param instance
		 *            the object that holds the values
		 * @return this builder
		 */
		protected B $fillValuesFrom(final C instance)
		{
			final ComponentPositionModel model = instance;
			this.width(model.width);
			this.height(model.height);
			this.xPosition(model.xPosition);
			this.yPosition(model.yPosition);
			return self();
		}

		/**
		 * Sets the width of the component
		 *
		 * @param width
		 *            the width of the component
		 * @return this builder
		 */
		public B width(final int width)
		{
			this.width = width;
			return self();
		}

		/**
		 * Sets the height of the component
		 *
		 * @param height
		 *            the height of the component
		 * @return this builder
		 */
		public B height(final int height)
		{
			this.height = height;
			return self();
		}

		/**
		 * Sets the x position of the component
		 *
		 * @param xPosition
		 *            the x position of the component
		 * @return this builder
		 */
		public B xPosition(final int xPosition)
		{
			this.xPosition = xPosition;
			return self();
		}

		/**
		 * Sets the y position of the component
		 *
		 * @param yPosition
		 *            the y position of the component
		 * @return this builder
		 */
		public B yPosition(final int yPosition)
		{
			this.yPosition = yPosition;
			return self();
		}

		/**
		 * Gets this builder in its own type
		 *
		 * @return this builder
		 */
		protected abstract B self();

		/**
		 * Builds the object with the values of this builder
		 *
		 * @return the new object
		 */
		public abstract C build();

		/**
		 * {@inheritDoc}
		 */
		@Override
		public String toString()
		{
			return "ComponentPositionModel.ComponentPositionModelBuilder(width=" + this.width
				+ ", height=" + this.height + ", xPosition=" + this.xPosition + ", yPosition="
				+ this.yPosition + ")";
		}
	}

	/**
	 * The builder that builds a {@link ComponentPositionModel} itself
	 */
	private static final class ComponentPositionModelBuilderImpl
		extends
			ComponentPositionModelBuilder<ComponentPositionModel, ComponentPositionModelBuilderImpl>
	{

		@Override
		protected ComponentPositionModelBuilderImpl self()
		{
			return this;
		}

		@Override
		public ComponentPositionModel build()
		{
			return new ComponentPositionModel(this);
		}
	}
}
