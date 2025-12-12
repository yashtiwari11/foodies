import React from "react";
import { Link } from "react-router-dom";
import "./Header.css";

const Header = () => {
  return (
    <div className="p-5 bg-light mb-4 rounded-3 mt-1 header">
      <div className="container-fluid py-5">
        <h1 className="display-5 fw-bold">Order your favorite food here</h1>
        <p className="col-md-8 fs-4">
          Discover delicious recipes, cooking tips, and culinary inspiration
          from around the world. Whether you're a seasoned chef or just starting
          out, Foodies has something for everyone!
        </p>

        <Link to="/explore" className="btn btn-primary">
          Explore
        </Link>
      </div>
    </div>
  );
};

export default Header;
