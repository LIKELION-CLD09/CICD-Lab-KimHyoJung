variable "app_name" {
  type    = string
  default = "my-app"
}

variable "image" {
  type    = string
  default = "my-app:v1"
}

variable "replicas" {
  type    = number
  default = 2
}

variable "mysql_password" {
  type      = string
  sensitive = true
}