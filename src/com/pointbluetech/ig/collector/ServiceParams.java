package com.pointbluetech.ig.collector;

import com.netiq.daas.common.CommonImpl;
import com.netiq.daas.common.DaaSException;
import org.codehaus.jettison.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ServiceParams {


    /**
     * Your collector configuration template defines the parameters
     * that are passed to your collector implementation. The
     * following constants define the parameter names that are
     * expected in the JSON request object.
     */

    private static final String HOST_PARAM = "server";
    private static final String PORT_PARAM = "port";
    private static final String PAGE_SIZE_LIMIT = "page-size-limit";
    private static final String SEARCH_CLASS = "dxml-search-class";
    public static final String CERTIFICATE_PARAM = "security-certificate";
    public static final String CUSTOM_QUERY = "custom-query";

    private int readTimeout =  600;


    private String searchClass;

    private String driverName;

    private String entitlementName;
    private String host;
    private int port;
    private int pageSizeLimit;

    private String customQuery;

    //public boolean accountCollection = false;

    public boolean trustAllCerts = true;

    public String serverCertificate;

    public String idmAccountID;

    public String attributeForAssociation;

    static final Logger LOGGER = LoggerFactory.getLogger(ServiceParams.class.getName());


    /**
     * Constructor
     *
     * @param jsonRequest JSON request object
     * @throws DaaSException thrown if errors occur
     */
    public ServiceParams(JSONObject jsonRequest)
            throws DaaSException
    {


        LOGGER.debug("Service Params"+jsonRequest.toString());

        // Example Check for MANDATORY parameter
        setSearchClass(CommonImpl.validateServiceParamString(jsonRequest, SEARCH_CLASS));

        LOGGER.debug("searchClass: " + searchClass);

        this.setHost(CommonImpl.validateServiceParamString(jsonRequest, HOST_PARAM));
        LOGGER.debug("host: " + host);
        this.setPort(CommonImpl.validateServiceParamInt(jsonRequest, PORT_PARAM).intValue());
        LOGGER.debug("port: " + port);
        this.trustAllCerts = CommonImpl.getServiceParamBoolean(jsonRequest, "trust-all-certs", true);
        LOGGER.debug("trustAllCerts: " + trustAllCerts);
        this.serverCertificate = CommonImpl.getServiceParamString(jsonRequest, CERTIFICATE_PARAM, null);
        LOGGER.debug("serverCertificate: " + serverCertificate);

        this.setPageSizeLimit(CommonImpl.getServiceParamInt(jsonRequest, PAGE_SIZE_LIMIT, 0));
        LOGGER.debug("pageSizeLimit: " + pageSizeLimit);
        this.setReadTimeout(CommonImpl.getServiceParamInt(jsonRequest, "read-timeout-secs", 1).intValue());
        LOGGER.debug("readTimeout: " + readTimeout);

        this.customQuery = CommonImpl.getServiceParamString(jsonRequest, CUSTOM_QUERY, null);
        LOGGER.debug("customQuery: " + customQuery);

           }



    private void setReadTimeout(int i) {
        this.readTimeout = i;
    }


    public final String getSearchClass()
    {
        return this.searchClass;
    }

    private void setSearchClass(String searchClass) throws DaaSException
    {

        this.searchClass = searchClass;

    }

    public String getDriverName() {
        return driverName;
    }

    public boolean getTrustAllCerts() {
        return trustAllCerts;
    }

    public String getServerCertificate() {
        return serverCertificate;
    }

    public int getReadTimeout() {
        return readTimeout;
    }

    public void setHost(String host) {
        this.host = host;
    }

    public String getHost() {
        return host;
    }

    public void setPageSizeLimit(int pageSizeLimit) {
        this.pageSizeLimit = pageSizeLimit;
    }

    public int getPageSizeLimit() {
        return pageSizeLimit;
    }

    public void setPort(int port) {
        this.port = port;
    }

    public int getPort() {
        return port;
    }

    public String getCustomQuery() {
        return customQuery;
    }




}
