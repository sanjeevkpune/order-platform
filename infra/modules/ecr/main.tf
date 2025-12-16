resource "aws_ecr_repository" "order_service" {
  name = "order-service"
}

resource "aws_ecr_repository" "inventory_service" {
  name = "inventory-service"
}