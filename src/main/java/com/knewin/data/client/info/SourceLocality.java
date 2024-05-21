package com.knewin.data.client.info;

import java.util.Objects;

/**
 * Class that contains the source locality filter information.
 *
 * @since 1.0.5
 */
public class SourceLocality {

	private Boolean inclusive;

	private String country;

	private String state;

	private String city;

	private SourceLocality(final Builder builder) {
		inclusive = builder.inclusive;
		country = builder.country;
		state = builder.state;
		city = builder.city;
	}


	public SourceLocality() {
	}


	/**
	 * Get the inclusive filter.
	 *
	 * @return the inclusive filter
	 */
	public Boolean getInclusive() {
		return inclusive;
	}


	/**
	 * Set the inclusive filter.
	 *
	 * @param inclusive <code>true</code> if this source locality should be added to the filter
	 *                and <code>false</code> otherwise
	 */
	public void setInclusive(final Boolean inclusive) {
		this.inclusive = inclusive;
	}


	/**
	 * Get the country name.
	 *
	 * @return the country name
	 */
	public String getCountry() {
		return country;
	}


	/**
	 * Set the country name.
	 *
	 * @param country the country name
	 */
	public void setCountry(final String country) {
		this.country = country;
	}


	/**
	 * Get the state name.
	 *
	 * @return the state name
	 */
	public String getState() {
		return state;
	}


	/**
	 * Set the state name.
	 *
	 * @param state the state name
	 */
	public void setState(final String state) {
		this.state = state;
	}


	/**
	 * Get the city name.
	 *
	 * @return the city name
	 */
	public String getCity() {
		return city;
	}


	/**
	 * Set the city name.
	 *
	 * @param city the city name
	 */
	public void setCity(final String city) {
		this.city = city;
	}


	@Override
	public String toString() {
		return "SourceLocality [inclusive=" + inclusive + ", country=" + country + ", state=" + state + ", city=" + city + "]";
	}


	@Override
	public int hashCode() {
		return Objects.hash(city, country, inclusive, state);
	}


	@Override
	public boolean equals(final Object obj) {
		if (this == obj) {
			return true;
		}
		if (obj == null) {
			return false;
		}
		if (getClass() != obj.getClass()) {
			return false;
		}
		final SourceLocality other = (SourceLocality) obj;
		return Objects.equals(city, other.city) && Objects.equals(country, other.country)
			&& Objects.equals(inclusive, other.inclusive) && Objects.equals(state, other.state);
	}


	public static Builder builder() {
		return new Builder();
	}

	public static final class Builder {

		private Boolean inclusive;

		private String country;

		private String state;

		private String city;

		private Builder() {
		}


		public Builder withInclusive(final Boolean inclusive) {
			this.inclusive = inclusive;
			return this;
		}


		public Builder withCountry(final String country) {
			this.country = country;
			return this;
		}


		public Builder withState(final String state) {
			this.state = state;
			return this;
		}


		public Builder withCity(final String city) {
			this.city = city;
			return this;
		}


		public SourceLocality build() {
			return new SourceLocality(this);
		}
	}

}
