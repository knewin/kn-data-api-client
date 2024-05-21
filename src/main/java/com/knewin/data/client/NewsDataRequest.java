package com.knewin.data.client;

import java.lang.reflect.Type;

import com.google.gson.reflect.TypeToken;
import com.knewin.data.client.info.DataResponseInfo;
import com.knewin.data.client.info.NewsDataInfo;
import com.knewin.data.client.info.NewsDataRequestInfo;

/**
 * Class responsible for requesting news from web service.
 *
 * @since 1.0.0
 *
 */
public class NewsDataRequest extends DataRequest<NewsDataRequestInfo, NewsDataInfo> {

	@Override
	protected Type getTypeToken() {
		return new TypeToken<DataResponseInfo<NewsDataInfo>>() {
		}.getType();
	}

}
