package com.project;

public class Venda {
  private Produto produto;
  private double valorPago;
  private double troco;

  public Venda(Produto produto, double valorPago, double troco) {
    this.produto = produto;
    setValorPago(valorPago);
    setTroco(troco);
  }

  public Produto getProduto() {
    return produto;
  }

  public void setProduto(Produto produto) {
    this.produto = produto;
  }

  public double getValorPago() {
    return valorPago;
  }

  public void setValorPago(double valorPago) {
    if (valorPago < 0) {
      throw new IllegalArgumentException("Valor pago não pode ser negativo.");
    }
    this.valorPago = valorPago;
  }

  public double getTroco() {
    return troco;
  }

  public void setTroco(double troco) {
    if (troco < 0) {
      throw new IllegalArgumentException("Troco não pode ser negativo.");
    }
    this.troco = troco;
  }

  // Método de negócio: validação da venda
  public boolean isVendaValida() {
    return produto != null && produto.getQuantidade() > 0 && valorPago >= produto.getPreco();
  }

  // Método de negócio: percentual de desconto
  public double getPercentualDesconto() {
    if (produto == null || produto.getPreco() == 0)
      return 0.0;
    double desconto = produto.getPreco() - valorPago;
    if (desconto <= 0)
      return 0.0;
    return (desconto / produto.getPreco()) * 100.0;
  }

  // Método de negócio: valor economizado
  public double getValorEconomizado() {
    if (produto == null)
      return 0.0;
    double desconto = produto.getPreco() - valorPago;
    return desconto > 0 ? desconto : 0.0;
  }

  // Método de negócio: verifica se houve troco
  public boolean houveTroco() {
    return troco > 0.0;
  }

  // Método de negócio: resumo da venda
  public String resumoVenda() {
    StringBuilder sb = new StringBuilder();
    sb.append("Produto: ").append(produto != null ? produto.getNome() : "N/A");
    sb.append(", Valor Pago: R$").append(String.format("%.2f", valorPago));
    sb.append(", Troco: R$").append(String.format("%.2f", troco));
    double desconto = getPercentualDesconto();
    if (desconto > 0) {
      sb.append(", Desconto: ").append(String.format("%.2f", desconto)).append("%");
    }
    return sb.toString();
  }

  public String getNomeProduto() {
    return produto != null ? produto.getNome() : "N/A";
  }
}