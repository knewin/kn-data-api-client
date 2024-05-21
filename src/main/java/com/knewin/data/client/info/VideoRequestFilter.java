package com.knewin.data.client.info;

import java.util.Set;

public class VideoRequestFilter {

	private Set<Integer> sourceIds;

	private Set<Integer> excludeSourceIds;

	private Set<String> languages;

	private String category;

	private String locality;

	private Set<SourceLocality> sourceLocalities;

	private String sincePublished;

	private String untilPublished;

	private String sinceCrawled;

	private String untilCrawled;

	private String sinceUniversal;

	private String untilUniversal;

	public Set<Integer> getSourceIds() {
		return sourceIds;
	}


	public void setSourceIds(final Set<Integer> sourceIds) {
		this.sourceIds = sourceIds;
	}


	public Set<Integer> getExcludeSourceIds() {
		return excludeSourceIds;
	}


	public void setExcludeSourceIds(final Set<Integer> excludeSourceIds) {
		this.excludeSourceIds = excludeSourceIds;
	}


	public Set<String> getLanguages() {
		return languages;
	}


	public void setLanguages(final Set<String> languages) {
		this.languages = languages;
	}


	public String getCategory() {
		return category;
	}


	public void setCategory(final String category) {
		this.category = category;
	}


	public String getLocality() {
		return locality;
	}


	public void setLocality(final String locality) {
		this.locality = locality;
	}


	public Set<SourceLocality> getSourceLocalities() {
		return sourceLocalities;
	}


	public void setSourceLocalities(final Set<SourceLocality> sourceLocalities) {
		this.sourceLocalities = sourceLocalities;
	}


	public String getSincePublished() {
		return sincePublished;
	}


	public void setSincePublished(final String sincePublished) {
		this.sincePublished = sincePublished;
	}


	public String getUntilPublished() {
		return untilPublished;
	}


	public void setUntilPublished(final String untilPublished) {
		this.untilPublished = untilPublished;
	}


	public String getSinceCrawled() {
		return sinceCrawled;
	}


	public void setSinceCrawled(final String sinceCrawled) {
		this.sinceCrawled = sinceCrawled;
	}


	public String getUntilCrawled() {
		return untilCrawled;
	}


	public void setUntilCrawled(final String untilCrawled) {
		this.untilCrawled = untilCrawled;
	}


	public String getSinceUniversal() {
		return sinceUniversal;
	}


	public void setSinceUniversal(final String sinceUniversal) {
		this.sinceUniversal = sinceUniversal;
	}


	public String getUntilUniversal() {
		return untilUniversal;
	}


	public void setUntilUniversal(final String untilUniversal) {
		this.untilUniversal = untilUniversal;
	}


	@Override
	public String toString() {
		return "VideoRequestFilter [sourceIds=" + sourceIds + ", excludeSourceIds=" + excludeSourceIds + ", languages="
			+ languages + ", category=" + category + ", locality=" + locality + ", sourceLocalities=" + sourceLocalities
			+ ", sincePublished=" + sincePublished + ", untilPublished=" + untilPublished + ", sinceCrawled="
			+ sinceCrawled + ", untilCrawled=" + untilCrawled + ", sinceUniversal=" + sinceUniversal + ", untilUniversal="
			+ untilUniversal + "]";
	}

}
