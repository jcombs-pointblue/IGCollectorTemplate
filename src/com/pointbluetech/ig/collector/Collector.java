package com.pointbluetech.ig.collector;

import com.netiq.daas.common.CommonImpl;
import com.netiq.daas.common.DaaSException;
import org.codehaus.jettison.json.JSONArray;
import org.codehaus.jettison.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Collector {
    static final Logger LOGGER = LoggerFactory.getLogger(Collector.class.getName());
    private ServiceParams m_serviceParams;
    private int m_pageSize = 0;

    private String m_user;
    private String m_password;
    private String m_hostName;
    public String m_b64Cert;
    private int m_port;
    private String m_keyStoreName;
    private String searchClass;
    private String m_sessionToken;

    public Collector(ServiceParams params) {
        m_serviceParams = params;
        // this.jsonRequest = jsonRequest;
    }

    public void shutdown() {

        //Do whatever is needed to gracefully shutdown and release resources

    }

    public void testConnection() throws DaaSException {

        //Validate connection and throw a DaaSException if it fails
    }

    public void setCollectionPageSize(int pageSize) throws DaaSException {
        //In this example, page size is ignored and we return the full result set in one chunk

        if (pageSize < 0)
        {
            throw new DaaSException("INVALID_PAGE_SIZE: " + pageSize, CommonImpl.TYPE_INVALID_REQUEST, CommonImpl.STATUS_ERROR);

        }

        m_pageSize = pageSize;
    }


    public JSONArray getChunkResults(JSONObject jsonRequest) throws DaaSException{

        //Do your collection here

        return new JSONArray();


    }

    public boolean hasMore() {
        return false; //We are always going to return all results
    }


    public void setCredentials(String user, String password) {
        LOGGER.debug("Setting Credentials");
        System.out.println("user: " + user + " password: " + password);
        m_user = user;
        m_password = password;
    }
}
