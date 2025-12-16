output "order_service_repo_url" {
  value = aws_ecr_repository.order_service.repository_url
}

output "inventory_service_repo_url" {
  value = aws_ecr_repository.inventory_service.repository_url
}