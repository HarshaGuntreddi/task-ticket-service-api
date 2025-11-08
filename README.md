# task-ticket-service-api

what this is

spring boot + mongodb backend
for tasks, tickets, sla tracking, audit trail

all single folder
no module/folder ceremony
drop it on github and it reads like:
"i can design a small but real service with ci/cd and k8s"

features (sketch)

- task / ticket api
  - create / update / assign / close
  - status + priority + due date
- sla tracking
  - compute breach vs target
  - expose field in dto
- audit trail
  - every change logged as audit entry
- mongo backend
  - task + audit collections
- http api
  - /api/tasks
  - /api/tasks/{id}
  - /api/tasks/{id}/events (audit)
- openapi
  - springdoc ui at /swagger-ui.html
- ops
  - actuator health / info / metrics
  - dockerfile
  - k8s deployment + service + configmap
  - github actions workflow for build + push

not production but not a toy
