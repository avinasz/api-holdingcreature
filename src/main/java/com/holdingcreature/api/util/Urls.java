package com.holdingcreature.api.util;

public class Urls {

	public static final String LOGIN = "/login";
	public static final String SEND_OTP = "/send-otp";
	public static final String VERIFY_OTP = "/verify-otp";
	public static final String PETBUSINESSESS_READ = "/api/pet-businesses/{pageNumber}/{perPage}";
	public static final String READ_USER = "/api/users/{userId}";

	public static final String PETBUSINESS_VERIFY = "/api/pet-businessess/{petBusinessId}/verify";
	public static final String PETBUSINESS_READ = "/api/pet-business/{petBusinessId}";
	public static final String PETBUSINESS_CONTENT_READ = "/api/restaurants/{petBusinessId}/content/{contentType}";
	public static final String PETBUSINESS_CONTENT_ADD = "/api/pet-business/{petBusinessId}/content/{contentType}";
	public static final String PETBUSINESS_CONTENT_UPDATE = "/api/pet-business/content/{contentId}";
	public static final String PETBUSINESS_OFFICIAL_INFO_EDIT = "/api/pet-business/{petBusinessId}/officials-informations";
	public static final String PET_SERVICE_ADD = "/api/add/pet-service";
	public static final String PET_SERVICE_DELETE = "/api/petservice/delete/{petServiceId}";
	public static final String PET_SERVICE_READ = "/api/petservice/read";
	public static final String PETBUSINESS_ADD_PET_SERVICE = "/api/petbusiness/add/petservice";
	public static final String PETBUSINESS_EDIT_PET_SERVICE = "/api/petbusiness/edit/petservice";
	public static final String PET_SERVICE_SEARCH_BY_NAME = "/api/pet-sertvices/search/{searchText}";
	public static final String GET_PETBUSINESS_BY_SERVICE_NAME = "api/petBusinesses/{serviceName}";


}
