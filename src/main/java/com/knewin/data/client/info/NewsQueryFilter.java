package com.knewin.data.client.info;

import java.util.Set;

import com.google.gson.annotations.SerializedName;

/**
 * Class that defines filters to be used in conjunction with the query to search for news. <br>
 * <br>
 * This class should be used to make calls through POST requests.
 *
 * @since 1.0.0
 */
public class NewsQueryFilter {

	@SerializedName("sourceId")
	private Set<Integer> sourceIdList;

	private Set<Integer> excludeSourceIds;

	private Set<String> language;

	private String category;

	private String locality;

	@SerializedName("sinceCrawled")
	private String crawledSinceDate;

	@SerializedName("untilCrawled")
	private String crawledUntilDate;

	@SerializedName("sincePublished")
	private String publishedSinceDate;

	@SerializedName("untilPublished")
	private String publishedUntilDate;

	private Set<SourceLocality> sourceLocalities;

	@SerializedName("sinceUniversal")
	private String universalSinceDate;

	@SerializedName("untilUniversal")
	private String universalUntilDate;

	private EditedNewsFilter edited;

	@SerializedName("input_type")
	private Set<String> inputTypes;

	public Set<Integer> getSourceIdList() {
		return sourceIdList;
	}


	public void setSourceIdList(final Set<Integer> sourceIdList) {
		this.sourceIdList = sourceIdList;
	}


	public Set<Integer> getExcludeSourceIds() {
		return excludeSourceIds;
	}


	public void setExcludeSourceIds(final Set<Integer> excludeSourceIds) {
		this.excludeSourceIds = excludeSourceIds;
	}


	public Set<String> getLanguage() {
		return language;
	}


	public void setLanguage(final Set<String> language) {
		this.language = language;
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


	public String getCrawledSinceDate() {
		return crawledSinceDate;
	}


	public void setCrawledSinceDate(final String crawledSinceDate) {
		this.crawledSinceDate = crawledSinceDate;
	}


	public String getCrawledUntilDate() {
		return crawledUntilDate;
	}


	public void setCrawledUntilDate(final String crawledUntilDate) {
		this.crawledUntilDate = crawledUntilDate;
	}


	public String getPublishedSinceDate() {
		return publishedSinceDate;
	}


	public void setPublishedSinceDate(final String publishedSinceDate) {
		this.publishedSinceDate = publishedSinceDate;
	}


	public String getPublishedUntilDate() {
		return publishedUntilDate;
	}


	public void setPublishedUntilDate(final String publishedUntilDate) {
		this.publishedUntilDate = publishedUntilDate;
	}


	public Set<SourceLocality> getSourceLocalities() {
		return sourceLocalities;
	}


	public void setSourceLocalities(final Set<SourceLocality> sourceLocalities) {
		this.sourceLocalities = sourceLocalities;
	}


	public String getUniversalSinceDate() {
		return universalSinceDate;
	}


	public void setUniversalSinceDate(final String universalSinceDate) {
		this.universalSinceDate = universalSinceDate;
	}


	public String getUniversalUntilDate() {
		return universalUntilDate;
	}


	public void setUniversalUntilDate(final String universalUntilDate) {
		this.universalUntilDate = universalUntilDate;
	}


	public EditedNewsFilter getEdited() {
		return edited;
	}


	public void setEdited(final EditedNewsFilter edited) {
		this.edited = edited;
	}


	@Override
	public String toString() {
		return "NewsQueryFilter [sourceIdList=" + sourceIdList + ", excludeSourceIds=" + excludeSourceIds + ", language="
			+ language + ", category=" + category + ", locality=" + locality + ", crawledSinceDate=" + crawledSinceDate
			+ ", crawledUntilDate=" + crawledUntilDate + ", publishedSinceDate=" + publishedSinceDate
			+ ", publishedUntilDate=" + publishedUntilDate + ", sourceLocalities=" + sourceLocalities
			+ ", universalSinceDate=" + universalSinceDate + ", universalUntilDate=" + universalUntilDate + ", edited="
			+ edited + "]";
	}


	public Set<String> getInputTypes() {
		return inputTypes;
	}


	public void setInputTypes(Set<String> inputTypes) {
		this.inputTypes = inputTypes;
	}
}
