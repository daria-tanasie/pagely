{{/* Chart name */}}
{{- define "pagely.name" -}}
{{- default .Chart.Name .Values.nameOverride | trunc 63 | trimSuffix "-" -}}
{{- end -}}

{{- define "pagely.fullname" -}}
{{- if .Values.fullnameOverride -}}
{{- .Values.fullnameOverride | trunc 63 | trimSuffix "-" -}}
{{- else -}}
{{- $name := include "pagely.name" . -}}
{{- if contains $name .Release.Name -}}
{{- .Release.Name | trunc 63 | trimSuffix "-" -}}
{{- else -}}
{{- printf "%s-%s" .Release.Name $name | trunc 63 | trimSuffix "-" -}}
{{- end -}}
{{- end -}}
{{- end -}}

{{- define "pagely.chart" -}}
{{- printf "%s-%s" .Chart.Name .Chart.Version | replace "+" "_" | trunc 63 | trimSuffix "-" -}}
{{- end -}}

{{- define "pagely.commonLabels" -}}
helm.sh/chart: {{ include "pagely.chart" . }}
app.kubernetes.io/part-of: pagely
app.kubernetes.io/managed-by: {{ .Release.Service }}
{{- end -}}

{{- define "pagely.postgresqlSelectorLabels" -}}
app.kubernetes.io/name: {{ include "pagely.name" . }}
app.kubernetes.io/instance: {{ .Release.Name }}
app.kubernetes.io/component: postgresql
{{- end -}}

{{- define "pagely.authSelectorLabels" -}}
app.kubernetes.io/name: {{ include "pagely.name" . }}
app.kubernetes.io/instance: {{ .Release.Name }}
app.kubernetes.io/component: auth
{{- end -}}

{{- define "pagely.booksSelectorLabels" -}}
app.kubernetes.io/name: {{ include "pagely.name" . }}
app.kubernetes.io/instance: {{ .Release.Name }}
app.kubernetes.io/component: books
{{- end -}}

{{- define "pagely.frontendSelectorLabels" -}}
app.kubernetes.io/name: {{ include "pagely.name" . }}
app.kubernetes.io/instance: {{ .Release.Name }}
app.kubernetes.io/component: frontend
{{- end -}}

{{- define "pagely.postgresqlName" -}}
{{- printf "%s-postgresql" (include "pagely.fullname" .) | trunc 63 | trimSuffix "-" -}}
{{- end -}}

{{- define "pagely.authName" -}}
{{- printf "%s-auth" (include "pagely.fullname" .) | trunc 63 | trimSuffix "-" -}}
{{- end -}}

{{- define "pagely.booksName" -}}
{{- printf "%s-books" (include "pagely.fullname" .) | trunc 63 | trimSuffix "-" -}}
{{- end -}}

{{- define "pagely.frontendName" -}}
{{- printf "%s-frontend" (include "pagely.fullname" .) | trunc 63 | trimSuffix "-" -}}
{{- end -}}

{{- define "pagely.configName" -}}
{{- printf "%s-config" (include "pagely.fullname" .) | trunc 63 | trimSuffix "-" -}}
{{- end -}}

{{- define "pagely.dbSecretName" -}}
{{- if .Values.postgresql.auth.existingSecret -}}
{{- .Values.postgresql.auth.existingSecret -}}
{{- else -}}
{{- printf "%s-db" (include "pagely.fullname" .) | trunc 63 | trimSuffix "-" -}}
{{- end -}}
{{- end -}}

{{- define "pagely.jwtSecretName" -}}
{{- printf "%s-jwt" (include "pagely.fullname" .) | trunc 63 | trimSuffix "-" -}}
{{- end -}}