# Micah Prescott Portfolio Application

I am making this application to host my online portfolio. I have a lot of experience with music and web development, so I am making a website to market both.

## Specs
- Spring Boot
- MySQL
- Flyway
- Spock with Groovy
- Maven

## Application Features
- Blog posting functionality
- Photo and file upload
- Blog and file tagging for easier organization and searching
- User authentication
- Ability to create slideshows which are made up of slides

### Rolling update
- `kubectl set image deployment portfolio-spring portfolio-spring=portfolio-spring:1.0.1`

---

## Google Cloud Commands

Project ID: `website-317315`

### Create secrets

google service account for file upload and other general services
- `kubectl create secret generic portfolio-spring-service-account --from-file=portfolio-spring-service-account.json=./portfolio-spring-service-account.json`
  

- `kubectl create secret generic gcloud --from-file=key.json=./website-317315-75a4dd85aad0.json`
- Export secret to text file
    - `echo -n '<VALUE>' > ./secret.txt`
    - `kubectl create secret generic <secret_name> --from-file=./secret.txt`
  
### Connect GKE to Cloud SQL
- `gcloud container clusters update autopilot-portfolio-cluster-1 --workload-pool=website-317315.svc.id.goog --zone us-east1`

### Create K8s Service Account
- `kubectl create serviceaccount --namespace default google-ksa`

### GSA Account
- `gcloud iam service-accounts create google-gsa`

### 
- `gcloud iam service-accounts add-iam-policy-binding \
  --role roles/iam.workloadIdentityUser \
  --member "serviceAccount:website-317315.svc.id.goog[default/ksa-google]" \
  sql-819@website-317315.iam.gserviceaccount.com`
  
- `kubectl annotate serviceaccount \
  --namespace default \
  ksa-google \
  iam.gke.io/gcp-service-account=sql-819@website-317315.iam.gserviceaccount.com`
  
- `kubectl create secret generic sqlauthproxy --from-file=service_account.json=./key.json`


### CONNECT KUBES TO CLOUD STORAGE
https://stackoverflow.com/questions/63664800/how-to-access-files-in-google-cloud-storage-through-gke-pods

- `kubectl apply -f storage-service-account.yaml`

- `gcloud iam service-accounts add-iam-policy-binding \
  --role roles/iam.workloadIdentityUser \
  --member "serviceAccount:website-317315.svc.id.goog[default/gke-access-gcs]" \
  portfolio-spring@website-317315.iam.gserviceaccount.com`
  
- `kubectl annotate serviceaccount \
  --namespace default \
  gke-access-gcs \
  iam.gke.io/gcp-service-account=portfolio-spring@website-317315.iam.gserviceaccount.com`