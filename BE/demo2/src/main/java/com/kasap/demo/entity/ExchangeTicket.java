package com.kasap.demo.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

@Entity
@Table(name = "EXCHANGETICKETS")
public class ExchangeTicket {

    @Id
    @Column(name = "SHORTNAME")
    private String shortName;

    @Column(name = "VALIDFROM")
    private LocalDateTime validFrom;

    @Column(name = "NAME")
    private String name;

    @Column(name = "COUNTRY")
    private String country;

    @Column(name = "MOVE")
    private String move;

    @Column(name = "AMOUNT")
    private Integer amount;

    @Column(name = "VALBUY")
    private String valBuy;

    @Column(name = "VALSELL")
    private String valSell;

    @Column(name = "VALMID")
    private String valMid;

    @Column(name = "CURRBUY")
    private Double currBuy;

    @Column(name = "CURRSELL")
    private Double currSell;

    @Column(name = "CURRMID")
    private Double currMid;

    @Column(name = "VERSION")
    private Integer version;

    @Column(name = "CNBMID")
    private String cnbMid;

    @Column(name = "ECBMID")
    private String ecbMid;

    public ExchangeTicket() {}

    public String getShortName() { return shortName; }
    public void setShortName(String shortName) { this.shortName = shortName; }
    public LocalDateTime getValidFrom() { return validFrom; }
    public void setValidFrom(LocalDateTime validFrom) { this.validFrom = validFrom; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }
    public String getMove() { return move; }
    public void setMove(String move) { this.move = move; }
    public Integer getAmount() { return amount; }
    public void setAmount(Integer amount) { this.amount = amount; }
    public String getValBuy() { return valBuy; }
    public void setValBuy(String valBuy) { this.valBuy = valBuy; }
    public String getValSell() { return valSell; }
    public void setValSell(String valSell) { this.valSell = valSell; }
    public String getValMid() { return valMid; }
    public void setValMid(String valMid) { this.valMid = valMid; }
    public Double getCurrBuy() { return currBuy; }
    public void setCurrBuy(Double currBuy) { this.currBuy = currBuy; }
    public Double getCurrSell() { return currSell; }
    public void setCurrSell(Double currSell) { this.currSell = currSell; }
    public Double getCurrMid() { return currMid; }
    public void setCurrMid(Double currMid) { this.currMid = currMid; }
    public Integer getVersion() { return version; }
    public void setVersion(Integer version) { this.version = version; }
    public String getCnbMid() { return cnbMid; }
    public void setCnbMid(String cnbMid) { this.cnbMid = cnbMid; }
    public String getEcbMid() { return ecbMid; }
    public void setEcbMid(String ecbMid) { this.ecbMid = ecbMid; }
}