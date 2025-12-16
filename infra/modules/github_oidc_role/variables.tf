variable "github_org" {
  type        = string
  description = "GitHub organization or username"
}

variable "github_repo" {
  type        = string
  description = "GitHub repository name"
}

variable "role_name" {
  type        = string
  default     = "github-oidc-role"
}

variable "aws_region" {
  type        = string
  default     = "ap-south-1"
}