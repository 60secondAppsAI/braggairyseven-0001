import http from "../http-common"; 

class PropertyPolicyService {
  getAllPropertyPolicys(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/propertyPolicy/propertyPolicys`, searchDTO);
  }
 

  get(propertyPolicyId) {
    return this.getRequest(`/propertyPolicy/${propertyPolicyId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/propertyPolicy?field=${matchData}`, null);
  }

  addPropertyPolicy(data) {
    return http.post("/propertyPolicy/addPropertyPolicy", data);
  }

  update(data) {
  	return http.post("/propertyPolicy/updatePropertyPolicy", data);
  }
  
  uploadImage(data,propertyPolicyId) {
  	return http.postForm("/propertyPolicy/uploadImage/"+propertyPolicyId, data);
  }




	postRequest(url, data) {
		return http.post(url, data);
      };

	getRequest(url, params) {
        return http.get(url, {
        	params: params
        });
    };

}

export default new PropertyPolicyService();
